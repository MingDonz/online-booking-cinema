package com.example.apigateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.UUID;

@Component
public class GatewayLoggingFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(GatewayLoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = System.currentTimeMillis();
        String existingId = exchange.getRequest().getHeaders().getFirst("X-Request-Id");
        String requestId = (existingId != null && !existingId.isBlank())
                ? existingId
                : UUID.randomUUID().toString().substring(0, 8);

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header("X-Request-Id", requestId)
                .build();
        ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();

        mutatedExchange.getResponse().beforeCommit(() -> {
            long duration = System.currentTimeMillis() - startTime;
            mutatedExchange.getResponse().getHeaders().set("X-Request-Id", requestId);
            mutatedExchange.getResponse().getHeaders().set("X-Gateway-Response-Time-Ms", String.valueOf(duration));
            return Mono.empty();
        });

        return chain.filter(mutatedExchange).then(Mono.fromRunnable(() -> {
            long duration = System.currentTimeMillis() - startTime;
            Route route = mutatedExchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
            URI targetUri = mutatedExchange.getAttribute(ServerWebExchangeUtils.GATEWAY_REQUEST_URL_ATTR);
            String routeId = route != null ? route.getId() : "unmatched";
            String target = targetUri != null ? targetUri.toString() : "-";
            String instance = mutatedExchange.getResponse().getHeaders().getFirst("X-Instance-Id");
            int status = mutatedExchange.getResponse().getStatusCode() != null
                    ? mutatedExchange.getResponse().getStatusCode().value()
                    : 0;

            log.info("[API-Gateway] {} {} -> route={} target={} status={} instance={} duration={}ms",
                    mutatedRequest.getMethod(),
                    mutatedRequest.getURI().getRawPath(),
                    routeId,
                    target,
                    status,
                    instance != null ? instance : "-",
                    duration);
        }));
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }
}
