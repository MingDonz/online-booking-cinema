# CineBooking

Ứng dụng đặt vé xem phim trực tuyến và quản trị rạp chiếu phim.

- `backend/` chứa API Java Spring Boot và Maven Wrapper.
- `fontend/` chứa ứng dụng Next.js, React và TypeScript.

## Chạy tại máy

1. Khởi động MySQL, tạo cơ sở dữ liệu theo URL JDBC trong `backend/src/main/resources/application.properties` và cấu hình thông tin kết nối.
2. Đặt biến môi trường `JWT_SECRET` bằng khóa riêng đủ mạnh. Nếu dùng thanh toán ZaloPay hoặc tải ảnh qua Cloudinary, đặt các biến môi trường tương ứng trong tệp cấu hình backend.
3. Trong `backend/`, chạy `.\mvnw.cmd spring-boot:run` trên Windows.
4. Trong `fontend/`, chạy `npm ci` rồi `npm run dev`.

Repo gồm mã nguồn và hướng dẫn. Dữ liệu mẫu của đồ án không được đóng gói.
