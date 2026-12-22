# CineBooking — Hệ Thống Đặt Vé Xem Phim & Quản Trị Rạp Chiếu Phim

Nền tảng đặt vé xem phim trực tuyến đầy đủ nghiệp vụ (khách hàng + quầy soát vé + quản trị hệ thống), gồm:
- **`backend/`**: REST API xây dựng bằng **Java 21 + Spring Boot 4.1.1**, MySQL, Spring Security JWT, ZaloPay Sandbox v2, Cloudinary và OpenAPI/Swagger.
- **`fontend/`**: Ứng dụng web **Next.js 15 + React 19 + TypeScript**, Tailwind CSS, GSAP, Framer Motion và sơ đồ ghế 2D thời gian thực.

---

## 1. Kiến trúc tổng thể & Tech Stack

```mermaid
flowchart LR
    subgraph Client["Frontend (Next.js 15 / React 19 - :3000)"]
        UI["Trang chủ & Khám phá phim\n(page.tsx)"]
        BOOK["Chọn ghế 2D & Đặt vé\n(booking/[showtimeId], SeatMap2D)"]
        WHEEL["Ưu đãi & Vòng quay\n(LuckyWheel.tsx)"]
        ADMIN["Trang Quản trị Admin\n(admin/page.tsx)"]
        API["API Client + JWT Storage\n(lib/api.ts, useSeatStore.ts)"]
    end

    subgraph Server["Backend (Spring Boot 4.1.1 / Java 21 - :8080)"]
        SEC["SecurityConfig + JwtAuthenticationFilter\n(Stateless RBAC: CUSTOMER / STAFF / ADMIN)"]
        CTRL["21 REST Controllers (/api/v1/**)"]
        SVC["Business Services\n(Booking, Payment, PriceRule, Coupon,\nLuckyWheel, Loyalty, Dashboard...)"]
        SCHED["Scheduler @Scheduled(30s)\nGiải phóng ghế giữ quá hạn 5 phút"]
    end

    subgraph External["Dữ liệu & Dịch vụ bên ngoài"]
        DB[("MySQL\n27 bảng JPA")]
        ZALO["ZaloPay Sandbox v2\n(HMAC-SHA256 Create/Query/Callback)"]
        CLOUD["Cloudinary\n(Upload Poster / Banner)"]
    end

    UI & BOOK & WHEEL & ADMIN --> API
    API -->|HTTP/JSON + Bearer JWT| SEC --> CTRL --> SVC
    SCHED --> SVC
    SVC --> DB
    SVC <-->|Payment & Callback| ZALO
    SVC -->|Upload Media| CLOUD
```

| Thành phần | Công nghệ sử dụng |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot 4.1.1, Spring Data JPA, Spring Security (Stateless JWT `jjwt 0.12.6`), Bean Validation, Lombok, SpringDoc OpenAPI 2.8.5, Cloudinary SDK 1.39.0, MySQL Connector |
| **Frontend** | Next.js 15.1, React 19.3, TypeScript 5.9, Tailwind CSS, GSAP, Framer Motion, Lucide React, Canvas Confetti, Three.js / R3F |
| **Cơ sở dữ liệu** | MySQL (`nguyenthanhnhan_2124110299`), 27 Entity JPA |

---

## 2. Cấu trúc mã nguồn

### `backend/src/main/java/com/example/demo2/`
- **`config/`**: `SecurityConfig` (JWT + RBAC + CORS), `ZaloPayConfig` (HMAC-SHA256), `CloudinaryConfig`, `OpenApiConfig`, `WebConfig`.
- **`controller/` (21 controllers)**: 
## Pháp 
`AuthController`, 
`MovieController`, `GenreController`, `CinemaController`, `ShowtimeController`, `SeatController`,`ReviewController`, `FavoriteController`,

## Minh 
 `TicketPriceRuleController`,`BookingController`, `PaymentController`, `CouponController`,

 ## Trọng
  `HolidayController`, `FnbItemController`,`BannerController`, `NotificationController`, `UserController`, `UserDeviceController`, `UploadController`, `DashboardController`.
 
  
- **`entity/` (27 entities)**: `User`, `UserDevice`, `Movie`, `Genre`, `MovieGenre`, `MovieCast`, `Banner`, `Cinema`, `CinemaRoom`, `Seat`, `Showtime`, `Holiday`, `TicketPriceRule`, `FnbItem`, `Booking`, `Ticket`, `BookingFnb`, `BookingStatusHistory`, `Coupon`, `PaymentAttempt`, `Refund`, `LoyaltyTransaction`, `LuckyWheelPrize`, `SpinHistory`, `Review`, `Favorite`, `Notification`.
- **`service/` & `service/impl/`**: Triển khai toàn bộ nghiệp vụ cốt lõi (22 cặp interface/impl).
- **`seeder/DataSeeder.java`**: Tự động khởi tạo dữ liệu mẫu idempotent (thể loại, phim, rạp, phòng, ghế, suất chiếu, bảng giá, bắp nước, coupon, tài khoản mẫu, đánh giá, 8 ô vòng quay may mắn).

### `fontend/src/`
- **`app/page.tsx`**: Trang khách hàng đa chế độ xem (Trang chủ, Phim đang chiếu/sắp chiếu, Rạp & Lịch chiếu, Ưu đãi/Kho voucher/Vòng quay, Thành viên CineClub & Vé đã đặt, modal Đăng nhập/Đăng ký).
- **`app/booking/page.tsx` & `app/booking/[showtimeId]/page.tsx`**: Luồng đặt vé theo suất chiếu (chọn ghế 2D, chọn bắp nước, áp mã giảm giá, thanh toán, nhận vé QR).
- **`app/admin/page.tsx`**: Bảng điều khiển quản trị với 7 tab (`dashboard`, `movies`, `showtimes`, `bookings`, `users`, `coupons`, `reviews`).
- **`components/SeatMap2D.tsx`**: Sơ đồ ghế 2D chia khối Trái / Giữa / Phải, hỗ trợ phóng to/thu nhỏ và hiển thị trạng thái `AVAILABLE` / `HOLD` / `BOOKED`.
- **`components/LuckyWheel.tsx`**: Vòng quay may mắn CineWheel 8 ô dùng SVG + GSAP animation + pháo hoa.
- **`lib/api.ts`**: Client gọi toàn bộ REST API `/api/v1/**`, tự gắn `Authorization: Bearer <token>`, xử lý lỗi và lưu session trong `localStorage`.
- **`stores/useSeatStore.ts`**: Store quản lý trạng thái ghế chọn và đồng bộ live từ `/api/v1/showtimes/{id}/seats`.

---

## 3. Sơ đồ quy trình (Workflow Diagrams)

### 3.1. Luồng Đặt vé, Giữ ghế 5 phút & Thanh toán ZaloPay

```mermaid
sequenceDiagram
    actor User as Khách hàng (Frontend)
    participant API as BookingController / Service
    participant Price as TicketPriceRule & CouponService
    participant Pay as PaymentService
    participant Zalo as ZaloPay Sandbox v2
    participant DB as MySQL

    User->>API: GET /showtimes/{id}/seats
    API-->>User: Sơ đồ ghế (AVAILABLE / HOLD / BOOKED) + giá theo loại ghế

    User->>API: POST /bookings (showtimeId, seatIds, fnbItems, couponCode)
    API->>DB: Giải phóng các đơn pending quá 5 phút
    API->>DB: Kiểm tra suất chiếu open, ghế đúng phòng/rạp, không trùng/bị khóa
    API->>Price: Tính giá động từng ghế + tổng F&B + kiểm tra & trừ giảm giá Coupon
    API->>DB: Tạo Booking (status=pending, payment=unpaid, holdExpiresAt=+5m), Tickets (QR), BookingFnb
    API-->>User: Trả về BookingResponseDTO + mã đơn BK-...

    alt Thanh toán ZaloPay Sandbox
        User->>Pay: POST /payments/zalopay/create/{bookingId}
        Pay->>Zalo: POST /v2/create (ký HMAC-SHA256)
        Zalo-->>Pay: order_url, qr_code, zp_trans_token
        Pay-->>User: Mở trang / QR ZaloPay
        Zalo->>Pay: POST /payments/zalopay/callback (hoặc User query /return)
        Pay->>DB: Xác nhận paid/confirmed, xóa holdExpiresAt
        Pay->>DB: Cộng điểm CineClub (+floor(total/1000)), cập nhật hạng, gửi Notification
    else Hết 5 phút không thanh toán
        Note over API,DB: @Scheduled(30s) releaseExpiredHoldBookings()
        API->>DB: Hủy đơn (cancelled), hoàn lượt Coupon, giải phóng ghế
    end
```

### 3.2. Vòng đời đơn đặt vé (Booking State Machine)

```mermaid
stateDiagram-v2
    [*] --> pending : POST /api/v1/bookings\n(Giữ ghế 5 phút, paymentStatus=unpaid)

    pending --> confirmed : Thanh toán thành công\n(ZaloPay / Quầy -> paymentStatus=paid,\ncộng điểm thưởng & gửi thông báo)
    pending --> cancelled : Khách hủy đơn\n(PUT /bookings/{id}/cancel)\nhoặc quá hạn 5 phút (SYSTEM)\n-> Giải phóng ghế & hoàn lượt Coupon

    confirmed --> cancelled : Yêu cầu hoàn tiền được ADMIN duyệt\n(POST /refunds -> PUT /refunds/{id}/process)\n-> paymentStatus=refunded,\nhoàn lượt Coupon & thu hồi điểm đã cộng

    confirmed --> [*] : Check-in QR vé & nhận F&B tại rạp
    cancelled --> [*]
```

### 3.3. Luồng Điểm thưởng CineClub, Kho Ưu Đãi & Vòng Quay CineWheel

```mermaid
flowchart LR
    BUY["Thanh toán đơn đặt vé"] --> EARN["Tích điểm tự động\n+floor(totalAmount / 1.000) điểm"]
    EARN --> TIER{"Cập nhật hạng thành viên"}
    TIER -->|< 200| B["Bronze"]
    TIER -->|200 - 499| S["Silver"]
    TIER -->|500 - 999| G["Gold"]
    TIER -->|>= 1.000| P["Platinum"]

    EARN --> REDEEM["Đổi Coupon bằng điểm\nPOST /coupons/{id}/redeem"]
    REDEEM --> APPLY["Áp dụng mã khi đặt vé\nPOST /coupons/apply"]

    EARN --> SPIN["Quay CineWheel (-200 điểm)\nPOST /lucky-wheel/spin"]
    SPIN --> WR["Weighted Random (8 ô giải)"]
    WR -->|POINTS| ADD["Cộng 50 / 100 / 200 / 1000 điểm"]
    WR -->|COUPON| CPN["Sinh mã CINE20K / CINE50K\n(HSD 30 ngày, 1 lượt)"]
    WR -->|FNB| POP["Sinh mã POPCORN-... 45.000đ\n(HSD 15 ngày, 1 lượt)"]
    WR -->|NO_PRIZE| NP["May mắn lần sau"]
```

### 3.4. Luồng Soát vé QR Check-in & Nhận Bắp nước (STAFF / ADMIN)

```mermaid
flowchart TD
    SCAN["Nhân viên quét mã vé TK-..."] --> E1{"Mã vé tồn tại\ntrong DB?"}
    E1 -->|Không| R1["Chặn: Cảnh báo vé giả / không hợp lệ"]
    E1 -->|Có| E2{"Đơn hàng đã\nthanh toán (paid)\nvà chưa hủy?"}
    E2 -->|Không| R2["Chặn: Vé chưa thanh toán hoặc đã hủy/hoàn tiền"]
    E2 -->|Có| E3{"Khớp rạp &\nsuất chiếu đang soát?"}
    E3 -->|Không| R3["Chặn: Sai cụm rạp hoặc sai suất chiếu"]
    E3 -->|Có| E4{"Trạng thái vé\nlà unchecked?"}
    E4 -->|checked| R4["Chặn: Vé đã được sử dụng trước đó"]
    E4 -->|unchecked| OK["Cập nhật checked + checkinAt\nCho phép vào phòng chiếu"]
    OK --> FNB["Quầy F&B: POST /bookings/{id}/fnb/claim\n(unclaimed -> claimed)"]
```

---

## 4. Nghiệp vụ cốt lõi (Business Logic)

### 4.1. Xác thực & Phân quyền RBAC (`SecurityConfig.java`)
- Cơ chế **Stateless JWT** (`BCryptPasswordEncoder`, thời hạn token 24h theo `jwt.expiration-ms=86400000`).
- **Công khai (Guest)**: Đăng ký/đăng nhập, xem danh mục (`movies`, `genres`, `cinemas`, `rooms`, `seats`, `showtimes`, `banners`, `fnb-items`, `holidays`, `lucky-wheel/prizes`, `coupons`), tính giá vé thử (`/ticket-price-rules/calculate`), callback/return của ZaloPay.
- **Khách hàng (`CUSTOMER`)**: Đặt vé, xem/hủy đơn của chính mình (`SecurityUtils.checkBookingAccess`), yêu cầu hoàn tiền, đổi/áp coupon, quay CineWheel, đánh giá phim, lưu phim yêu thích, cập nhật hồ sơ & xem lịch sử điểm.
- **Nhân viên (`STAFF`)**: Toàn bộ quyền xem cấu hình kinh doanh (`coupons`, `ticket-price-rules`), soát vé QR (`/bookings/tickets/check-in`), xuất bắp nước (`/bookings/{id}/fnb/claim`), xử lý thanh toán tại quầy (`/payments/process`), xem danh sách hoàn tiền.
- **Quản trị viên (`ADMIN`)**: Toàn quyền CRUD danh mục & cấu hình giá/coupon, duyệt/từ chối hoàn tiền (`/refunds/{id}/process`), giải phóng đơn hết hạn thủ công, quản lý người dùng, duyệt đánh giá và xem Dashboard doanh thu (`/api/v1/admin/**`).

### 4.2. Giữ ghế 5 phút & Chống đặt trùng (`BookingServiceImpl.java`)
1. Trước mỗi lần tạo đơn, hệ thống gọi `releaseExpiredHoldBookings()` để dọn các đơn `pending` quá hạn `5 phút` (`SEAT_HOLD_MINUTES = 5`). Ngoài ra tác vụ nền `@Scheduled(fixedRate = 30000)` chạy tự động mỗi 30 giây.
2. Kiểm tra đầy đủ tính hợp lệ: suất chiếu phải đang `open`, không lệch `cinemaId`, không gửi trùng `seatId` trong cùng request, tất cả ghế phải thuộc đúng phòng chiếu của suất chiếu.
3. Ghế bị coi là **đang khóa** nếu thuộc vé của đơn đã `paid/confirmed/completed` **hoặc** đơn `pending` còn trong hạn `holdExpiresAt`.
4. Mỗi ghế hợp lệ được sinh mã vé `TK-<suffix>-<seatNumber>` kèm URL mã QR.

### 4.3. Tính giá vé động (`TicketPriceRuleServiceImpl.java`)
Giá từng ghế được xác định dựa trên **6 chiều**:
- Cụm rạp (`cinemaId`), định dạng chiếu (`2D` / `3D` / `IMAX`), loại ghế (`standard` / `vip` / `couple`), đối tượng khách hàng (`adult` / `student`...).
- Loại ngày (`dayType`): `holiday` (tra bảng `holidays`) → `weekend` (Thứ 7, Chủ Nhật) → `weekday`.
- Khung giờ (`timeSlot`): `morning` (trước `12:00`), `regular` (`12:00` – `18:00`), `evening` (sau `18:00`).
- Hệ thống chấm điểm độ khớp chi tiết của các rule phù hợp để chọn rule cụ thể nhất; nếu chưa có rule sẽ áp dụng bảng giá mặc định.

### 4.4. Mã giảm giá (Coupon) & Điểm thưởng (`CouponServiceImpl.java`)
- Kiểm tra trạng thái `active`, khoảng hiệu lực (`validFrom` – `validTo`), tổng lượt sử dụng (`usageLimit`), giá trị đơn tối thiểu (`minOrderAmount`) và giới hạn theo người dùng (`perUserLimit`).
- **Quy tắc gắn với CineClub**: Người dùng phải **đổi mã bằng điểm thưởng** (`/coupons/{id}/redeem`, ghi nhận giao dịch `LoyaltyTransaction`) trước khi áp dụng mã vào đơn hàng; số lượt dùng không vượt quá số lượt đã đổi.
- Hỗ trợ giảm theo `percentage` (có trần `maxDiscount`) hoặc `fixed_amount`, đảm bảo tổng tiền không âm. Khi đơn bị hủy hoặc hoàn tiền, `usedCount` của coupon được hoàn lại.

### 4.5. Thanh toán, Tích điểm & Hoàn tiền (`PaymentServiceImpl.java`)
- **ZaloPay Sandbox v2**: Tạo đơn (`/v2/create`) với `app_trans_id` theo định dạng `yyMMdd_<bookingId>_<rand>` (GMT+7), tối thiểu 1.000 VNĐ, ký `HMAC-SHA256` bằng `key1`; xác thực callback/query để chốt đơn.
- **Tích điểm & Hạng thành viên**: Khi đơn chuyển `paid/confirmed`, cộng `floor(totalAmount / 1000)` điểm vào `user.loyaltyPoints` và cập nhật `memberTier` (`bronze` < 200, `silver` ≥ 200, `gold` ≥ 500, `platinum` ≥ 1000), đồng thời gửi thông báo `in_app`.
- **Hoàn tiền (`Refund`)**: Chỉ áp dụng cho đơn đã `paid` và chưa có yêu cầu hoàn tiền đang chờ/đã xử lý. Khi Admin duyệt (`approve = true`), đơn chuyển `cancelled` + `refunded`, hoàn lượt coupon, **thu hồi lại toàn bộ điểm thưởng đã tích từ đơn đó** và gửi thông báo hoàn tiền.


---

## 5. Nhóm REST API chính (`/api/v1`)

| Nhóm | Prefix | Chức năng tiêu biểu |
| :--- | :--- | :--- |
| **Auth & User** | `/auth`, `/users`, `/user-devices` | Đăng ký, đăng nhập JWT, đổi mật khẩu, hồ sơ cá nhân, lịch sử điểm thưởng, quản lý user (Admin) |
| **Danh mục Phim & Rạp** | `/movies`, `/genres`, `/cinemas`, `/rooms`, `/seats`, `/showtimes`, `/banners` | Xem phim đang chiếu/sắp chiếu, diễn viên, lịch chiếu, sơ đồ ghế theo suất chiếu, CRUD (Admin) |
| **Giá vé & Bắp nước** | `/ticket-price-rules`, `/holidays`, `/fnb-items` | Cấu hình & tính giá vé động, ngày lễ, danh sách combo F&B |
| **Đặt vé & Soát vé** | `/bookings` | Tạo đơn giữ ghế 5p, xem đơn theo ID/mã, hủy đơn, check-in QR, xuất F&B, giải phóng ghế hết hạn |
| **Thanh toán & Hoàn tiền** | `/payments`, `/refunds` | Thanh toán tại quầy, tạo/query/callback ZaloPay Sandbox, yêu cầu & duyệt hoàn tiền |
| **Ưu đãi & Tương tác** | `/coupons`, `/lucky-wheel`, `/reviews`, `/favorites`, `/notifications` | Đổi/áp mã giảm giá, quay thưởng CineWheel, đánh giá phim, phim yêu thích, thông báo |
| **Quản trị & Media** | `/admin/dashboard/summary`, `/uploads/image` | Thống kê doanh thu/top phim/phương thức thanh toán, upload ảnh lên Cloudinary |

---

## 6. Hướng dẫn chạy dự án tại máy

### Yêu cầu môi trường
- **JDK 21**, **MySQL 8.x** (port `3306`), **Node.js 20+**.

### Bước 1 — Cấu hình & chạy Backend (`:8080`)
1. Khởi động MySQL và tạo database `nguyenthanhnhan_2124110299` (hoặc chỉnh `spring.datasource.*` trong [application.properties](file:///d:/cinema-microservice/backend/src/main/resources/application.properties)).
2. (Tùy chọn) Đặt biến môi trường `JWT_SECRET`, `ZALOPAY_KEY1`, `ZALOPAY_KEY2`, `CLOUDINARY_*` nếu tích hợp sandbox thật.
3. Chạy Backend:
   ```powershell
   cd d:\cinema-microservice\backend
   .\mvnw.cmd spring-boot:run
   ```
   - API Base URL: `http://localhost:8080/api/v1`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`

### Bước 2 — Chạy Frontend (`:3000`)
```powershell
cd d:\cinema-microservice\fontend
npm ci
npm run dev
```
- Truy cập giao diện khách hàng: `http://localhost:3000`
- Truy cập trang quản trị: `http://localhost:3000/admin`

### Tài khoản mẫu (tự động seed bởi `DataSeeder`)
| Vai trò | Email | Mật khẩu |
| :--- | :--- | :--- |
| **Khách hàng (`CUSTOMER`)** | `khachhang@gmail.com` | `Customer@123` |
| **Quản trị viên (`ADMIN`)** | `admin@cinema.com` | `Admin@123` |
| **Nhân viên (`STAFF`)** | `staff@cinema.com` | `Staff@123` |
