package com.example.bookingservice.config;

import feign.Response;
import feign.ResponseInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collection;

/**
 * Logs which downstream instance handled each OpenFeign LoadBalancer request.
 */
@Configuration
public class FeignConfig {

    private static final Logger log = LoggerFactory.getLogger(FeignConfig.class);

    @Bean
    public ResponseInterceptor instanceLoggingInterceptor() {
        return (context, chain) -> {
            Response response = context.response();
            Collection<String> headers = response.headers().get("X-Instance-Id");
            String instanceId = (headers != null && !headers.isEmpty())
                    ? headers.iterator().next()
                    : "unknown";
            log.info("[OpenFeign + LoadBalancer] {} {} -> status={} served by instance={}",
                    response.request().httpMethod(),
                    response.request().url(),
                    response.status(),
                    instanceId);
            return chain.next(context);
        };
    }
}
