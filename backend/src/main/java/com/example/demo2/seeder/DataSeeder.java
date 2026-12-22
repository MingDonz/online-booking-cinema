package com.example.demo2.seeder;

import com.example.demo2.entity.*;
import com.example.demo2.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final MovieGenreRepository movieGenreRepository;
    private final MovieCastRepository movieCastRepository;
    private final CinemaRepository cinemaRepository;
    private final CinemaRoomRepository cinemaRoomRepository;
    private final BannerRepository bannerRepository;
    private final HolidayRepository holidayRepository;
    private final UserRepository userRepository;

    // Repositories cho Tuần 2
    private final SeatRepository seatRepository;
    private final ShowtimeRepository showtimeRepository;
    private final TicketPriceRuleRepository ticketPriceRuleRepository;
    private final FnbItemRepository fnbItemRepository;
    private final TicketRepository ticketRepository;
    private final BookingRepository bookingRepository;

    // Repositories cho Tuần 3
    private final CouponRepository couponRepository;
    private final BookingFnbRepository bookingFnbRepository;
    private final BookingStatusHistoryRepository bookingStatusHistoryRepository;
    private final PaymentAttemptRepository paymentAttemptRepository;
    private final RefundRepository refundRepository;
    private final LoyaltyTransactionRepository loyaltyTransactionRepository;
    private final PasswordEncoder passwordEncoder;
    private final ReviewRepository reviewRepository;
    private final FavoriteRepository favoriteRepository;
    private final LuckyWheelPrizeRepository luckyWheelPrizeRepository;

    @Override
    @Transactional
    public void run(String... args) {
        seedWeek1Data();
        seedWeek2Data();
        seedWeek3Data();
        syncDefaultUsersAndPasswords();
        seedReviewAndFavoriteData();
        seedLuckyWheelPrizes();
    }

    private void seedWeek1Data() {
        if (genreRepository.count() > 0) {
            log.info("Dữ liệu mẫu Tuần 1 đã tồn tại.");
            return;
        }

        log.info("Bắt đầu khởi tạo dữ liệu mẫu Tuần 1...");

        // 1. Thể loại phim (Genres)
        Genre hanhDong = genreRepository.save(Genre.builder().name("Hành Động").slug("hanh-dong").build());
        Genre kinhDi = genreRepository.save(Genre.builder().name("Kinh Dị").slug("kinh-di").build());
        Genre haiHuoc = genreRepository.save(Genre.builder().name("Hài Hước").slug("hai-huoc").build());
        Genre tinhCam = genreRepository.save(Genre.builder().name("Tình Cảm").slug("tinh-cam").build());
        Genre hoatHinh = genreRepository.save(Genre.builder().name("Hoạt Hình").slug("hoat-hinh").build());
        Genre sciFi = genreRepository.save(Genre.builder().name("Khoa Học Viễn Tưởng").slug("khoa-hoc-vien-tuong").build());
        Genre phieuLuu = genreRepository.save(Genre.builder().name("Phiêu Lưu").slug("phieu-luu").build());
        Genre tamLy = genreRepository.save(Genre.builder().name("Tâm Lý").slug("tam-ly").build());

        // 2. Phim (Movies)
        Movie mai = movieRepository.save(Movie.builder()
                .title("Mai")
                .description("Câu chuyện về cuộc đời của Mai, một phụ nữ làm nghề massage trị liệu với nhiều uẩn khúc trong quá khứ.")
                .durationMinutes(131)
                .ageRating("C18")
                .language("Tiếng Việt")
                .director("Trấn Thành")
                .status("now_showing")
                .releaseDate(LocalDate.of(2024, 2, 10))
                .endDate(LocalDate.of(2026, 12, 31))
                .posterUrl("https://images.unsplash.com/photo-1489599849927-2ee91cede3ba")
                .trailerUrl("https://www.youtube.com/watch?v=EX6clvId19s")
                .build());

        movieGenreRepository.save(MovieGenre.builder().movie(mai).genre(tamLy).build());
        movieGenreRepository.save(MovieGenre.builder().movie(mai).genre(tinhCam).build());

        movieCastRepository.save(MovieCast.builder().movie(mai).roleType("director").personName("Trấn Thành").displayOrder(1).build());
        movieCastRepository.save(MovieCast.builder().movie(mai).roleType("actor").personName("Phương Anh Đào").characterName("Mai").displayOrder(2).build());
        movieCastRepository.save(MovieCast.builder().movie(mai).roleType("actor").personName("Tuấn Trần").characterName("Dương").displayOrder(3).build());

        Movie dune2 = movieRepository.save(Movie.builder()
                .title("Dune: Hành Tinh Cát - Phần 2")
                .description("Paul Atreides hợp tác cùng Chani và người Fremen trong cuộc báo thù chống lại những kẻ đã hủy hoại gia tộc mình.")
                .durationMinutes(166)
                .ageRating("C16")
                .language("Tiếng Anh - Phụ đề Tiếng Việt")
                .director("Denis Villeneuve")
                .status("now_showing")
                .releaseDate(LocalDate.of(2024, 3, 1))
                .endDate(LocalDate.of(2026, 12, 31))
                .posterUrl("/images/posters/dune2.jpg")
                .trailerUrl("https://www.youtube.com/watch?v=Way9Dexny3w")
                .build());

        movieGenreRepository.save(MovieGenre.builder().movie(dune2).genre(sciFi).build());
        movieGenreRepository.save(MovieGenre.builder().movie(dune2).genre(phieuLuu).build());
        movieGenreRepository.save(MovieGenre.builder().movie(dune2).genre(hanhDong).build());

        movieCastRepository.save(MovieCast.builder().movie(dune2).roleType("director").personName("Denis Villeneuve").displayOrder(1).build());
        movieCastRepository.save(MovieCast.builder().movie(dune2).roleType("actor").personName("Timothée Chalamet").characterName("Paul Atreides").displayOrder(2).build());
        movieCastRepository.save(MovieCast.builder().movie(dune2).roleType("actor").personName("Zendaya").characterName("Chani").displayOrder(3).build());

        Movie kungfuPanda = movieRepository.save(Movie.builder()
                .title("Kung Fu Panda 4")
                .description("Po chuẩn bị trở thành Thủ lĩnh Tinh thần của Thung lũng Bình Yên và phải tìm kiếm một Thần Long Đại Hiệp mới.")
                .durationMinutes(94)
                .ageRating("P")
                .language("Lồng tiếng Việt / Phụ đề")
                .director("Mike Mitchell")
                .status("now_showing")
                .releaseDate(LocalDate.of(2024, 3, 8))
                .endDate(LocalDate.of(2026, 12, 31))
                .posterUrl("/images/posters/kungfupanda4.jpg")
                .trailerUrl("https://www.youtube.com/watch?v=_inKs4eeHiI")
                .build());

        movieGenreRepository.save(MovieGenre.builder().movie(kungfuPanda).genre(hoatHinh).build());
        movieGenreRepository.save(MovieGenre.builder().movie(kungfuPanda).genre(haiHuoc).build());
        movieGenreRepository.save(MovieGenre.builder().movie(kungfuPanda).genre(phieuLuu).build());

        // 3. Cụm rạp & Phòng chiếu (Cinemas & CinemaRooms)
        Cinema cgvVincom = cinemaRepository.save(Cinema.builder()
                .name("CGV Vincom Đồng Khởi")
                .address("Tầng 3, TTTM Vincom Center, 72 Lê Thánh Tôn, Bến Nghé")
                .city("Hồ Chí Minh")
                .district("Quận 1")
                .phone("1900 6017")
                .email("cgv_dongkhoi@cgv.vn")
                .latitude(new BigDecimal("10.7779"))
                .longitude(new BigDecimal("106.7018"))
                .build());

        cinemaRoomRepository.save(CinemaRoom.builder().cinema(cgvVincom).name("Phòng 1 (IMAX)").roomType("IMAX").totalSeats(120).status("active").build());
        cinemaRoomRepository.save(CinemaRoom.builder().cinema(cgvVincom).name("Phòng 2 (Gold Class)").roomType("2D").totalSeats(48).status("active").build());
        cinemaRoomRepository.save(CinemaRoom.builder().cinema(cgvVincom).name("Phòng 3 (Standard)").roomType("2D").totalSeats(90).status("active").build());

        Cinema lotteCanTho = cinemaRepository.save(Cinema.builder()
                .name("Lotte Cinema Cần Thơ")
                .address("Tầng 3 Lotte Mart, 84 Mậu Thân, An Hòa")
                .city("Cần Thơ")
                .district("Ninh Kiều")
                .phone("0292 3696 868")
                .email("lotte_cantho@lotte.vn")
                .latitude(new BigDecimal("10.0452"))
                .longitude(new BigDecimal("105.7469"))
                .build());

        cinemaRoomRepository.save(CinemaRoom.builder().cinema(lotteCanTho).name("Cinema 1").roomType("2D").totalSeats(80).status("active").build());
        cinemaRoomRepository.save(CinemaRoom.builder().cinema(lotteCanTho).name("Cinema 2 (3D)").roomType("3D").totalSeats(75).status("active").build());

        Cinema galaxyNguyenDu = cinemaRepository.save(Cinema.builder()
                .name("Galaxy Nguyễn Du")
                .address("116 Nguyễn Du, Phường Bến Thành")
                .city("Hồ Chí Minh")
                .district("Quận 1")
                .phone("1900 2224")
                .email("galaxy_nguyendu@galaxy.vn")
                .latitude(new BigDecimal("10.7735"))
                .longitude(new BigDecimal("106.6934"))
                .build());

        cinemaRoomRepository.save(CinemaRoom.builder().cinema(galaxyNguyenDu).name("Screen 1").roomType("2D").totalSeats(100).status("active").build());
        cinemaRoomRepository.save(CinemaRoom.builder().cinema(galaxyNguyenDu).name("Screen 2").roomType("2D").totalSeats(85).status("active").build());

        // 4. Banner quảng cáo
        bannerRepository.save(Banner.builder()
                .title("Dune 2 - Bom tấn viễn tưởng không thể bỏ lỡ")
                .imageUrl("https://images.unsplash.com/photo-1536440136628-849c177e76a1")
                .linkUrl("/movies/" + dune2.getId())
                .targetType("movie")
                .targetId(dune2.getId())
                .displayOrder(1)
                .isActive(true)
                .startDate(LocalDate.of(2024, 1, 1))
                .endDate(LocalDate.of(2026, 12, 31))
                .build());

        bannerRepository.save(Banner.builder()
                .title("Ưu đãi thành viên - Giảm 20% bắp nước mỗi thứ Tư")
                .imageUrl("https://images.unsplash.com/photo-1572177812156-58036aae439c")
                .linkUrl("/promotions/member-wednesday")
                .targetType("event")
                .displayOrder(2)
                .isActive(true)
                .startDate(LocalDate.of(2024, 1, 1))
                .endDate(LocalDate.of(2026, 12, 31))
                .build());

        // 5. Ngày lễ (Holidays)
        holidayRepository.save(Holiday.builder().holidayDate(LocalDate.of(2026, 1, 1)).name("Tết Dương Lịch").type("national").build());
        holidayRepository.save(Holiday.builder().holidayDate(LocalDate.of(2026, 4, 30)).name("Ngày Giải phóng Miền Nam").type("national").build());
        holidayRepository.save(Holiday.builder().holidayDate(LocalDate.of(2026, 5, 1)).name("Quốc tế Lao động").type("national").build());
        holidayRepository.save(Holiday.builder().holidayDate(LocalDate.of(2026, 9, 2)).name("Quốc Khánh").type("national").build());

        // 6. Tài khoản mẫu
        if (!userRepository.existsByEmail("admin@cinema.com")) {
            userRepository.save(User.builder()
                    .fullName("Quản Trị Viên")
                    .email("admin@cinema.com")
                    .phone("0901234567")
                    .passwordHash(passwordEncoder.encode("Admin@123"))
                    .role("ADMIN")
                    .loyaltyPoints(1000)
                    .memberTier("platinum")
                    .status("active")
                    .build());
        }

        if (!userRepository.existsByEmail("khachhang@gmail.com")) {
            userRepository.save(User.builder()
                    .fullName("Nguyễn Văn A")
                    .email("khachhang@gmail.com")
                    .phone("0912345678")
                    .passwordHash(passwordEncoder.encode("Customer@123"))
                    .role("CUSTOMER")
                    .loyaltyPoints(50)
                    .memberTier("bronze")
                    .status("active")
                    .build());
        }

        log.info("Khởi tạo dữ liệu mẫu Tuần 1 hoàn tất!");
    }

    private void seedWeek2Data() {
        seedSeats();
        seedTicketPriceRules();
        seedShowtimes();
        seedFnbItems();
        seedSampleBookingsAndTickets();
    }

    private void seedSeats() {
        if (seatRepository.count() > 0) {
            log.info("Dữ liệu ghế đã tồn tại.");
            return;
        }

        log.info("Tự động sinh ma trận ghế cho tất cả phòng chiếu...");
        List<CinemaRoom> rooms = cinemaRoomRepository.findAll();

        for (CinemaRoom room : rooms) {
            int rows = 8;
            int cols = 10;
            Set<String> vipRows = new HashSet<>(Arrays.asList("D", "E", "F"));
            Set<String> coupleRows = new HashSet<>(Collections.singletonList("H"));

            if ("IMAX".equalsIgnoreCase(room.getRoomType())) {
                rows = 10;
                cols = 12;
                vipRows = new HashSet<>(Arrays.asList("D", "E", "F", "G"));
                coupleRows = new HashSet<>(Collections.singletonList("J"));
            } else if ("Phòng 2 (Gold Class)".equalsIgnoreCase(room.getName())) {
                rows = 6;
                cols = 8;
                vipRows = new HashSet<>(Arrays.asList("C", "D"));
                coupleRows = new HashSet<>(Collections.singletonList("F"));
            }

            List<Seat> seats = new ArrayList<>();
            for (int r = 1; r <= rows; r++) {
                char rowChar = (char) ('A' + r - 1);
                String rowName = String.valueOf(rowChar);

                String seatType = "standard";
                if (coupleRows.contains(rowName)) {
                    seatType = "couple";
                } else if (vipRows.contains(rowName)) {
                    seatType = "vip";
                }

                for (int c = 1; c <= cols; c++) {
                    String seatNumber = String.format("%s%02d", rowName, c);
                    seats.add(Seat.builder()
                            .cinemaRoom(room)
                            .seatNumber(seatNumber)
                            .seatType(seatType)
                            .rowIndex(r)
                            .colIndex(c)
                            .build());
                }
            }

            seatRepository.saveAll(seats);
            room.setTotalSeats(seats.size());
            cinemaRoomRepository.save(room);
        }
        log.info("Sinh ma trận ghế thành công!");
    }

    private void seedTicketPriceRules() {
        if (ticketPriceRuleRepository.count() > 0) {
            log.info("Dữ liệu bảng giá vé đã tồn tại.");
            return;
        }

                log.info("Khởi tạo danh mục quy tắc tính giá vé (Ticket Price Rules)...");

        // Quy tắc chuẩn 2D
        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("standard").dayType("weekday").timeSlot("morning")
                .customerType("adult").price(new BigDecimal("65000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("standard").dayType("weekday").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("75000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("standard").dayType("weekend").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("95000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("standard").dayType("holiday").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("110000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("vip").dayType("weekday").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("90000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("vip").dayType("weekend").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("115000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("2D").seatType("couple").dayType("weekend").timeSlot("evening")
                .customerType("adult").price(new BigDecimal("190000.00")).isActive(true).build());

        // Quy tắc 3D
        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("3D").seatType("standard").dayType("weekday").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("110000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("3D").seatType("standard").dayType("weekend").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("135000.00")).isActive(true).build());

        // Quy tắc IMAX
        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("IMAX").seatType("standard").dayType("weekday").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("150000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("IMAX").seatType("standard").dayType("weekend").timeSlot("regular")
                .customerType("adult").price(new BigDecimal("180000.00")).isActive(true).build());

        ticketPriceRuleRepository.save(TicketPriceRule.builder()
                .screenType("IMAX").seatType("vip").dayType("weekend").timeSlot("evening")
                .customerType("adult").price(new BigDecimal("220000.00")).isActive(true).build());

        log.info("Khởi tạo bảng giá vé hoàn tất!");
    }

    private void seedShowtimes() {
        if (showtimeRepository.count() > 0) {
            log.info("Dữ liệu suất chiếu đã tồn tại.");
            return;
        }

        log.info("Khởi tạo lịch chiếu mẫu (Showtimes)...");
        List<Movie> movies = movieRepository.findAll();
        List<CinemaRoom> rooms = cinemaRoomRepository.findAll();

        if (movies.isEmpty() || rooms.isEmpty()) return;

        Movie mai = movies.stream().filter(m -> m.getTitle().contains("Mai")).findFirst().orElse(movies.get(0));
        Movie dune2 = movies.stream().filter(m -> m.getTitle().contains("Dune")).findFirst().orElse(movies.get(0));
        Movie kungfu = movies.stream().filter(m -> m.getTitle().contains("Panda")).findFirst().orElse(movies.get(0));

        CinemaRoom imaxRoom = rooms.stream().filter(r -> "IMAX".equalsIgnoreCase(r.getRoomType())).findFirst().orElse(rooms.get(0));
        CinemaRoom room2D_1 = rooms.stream().filter(r -> "2D".equalsIgnoreCase(r.getRoomType())).findFirst().orElse(rooms.get(0));
        CinemaRoom room2D_2 = rooms.size() > 2 ? rooms.get(2) : room2D_1;

        LocalDate today = LocalDate.now();

        // Lịch chiếu hôm nay & ngày mai
        for (int dayOffset = 0; dayOffset <= 2; dayOffset++) {
            LocalDate date = today.plusDays(dayOffset);

            // IMAX Room: chiếu Dune 2
            showtimeRepository.save(Showtime.builder()
                    .movie(dune2)
                    .cinemaRoom(imaxRoom)
                    .showDate(date)
                    .startTime(LocalTime.of(10, 0))
                    .screenFormat("IMAX")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(dune2)
                    .cinemaRoom(imaxRoom)
                    .showDate(date)
                    .startTime(LocalTime.of(14, 0))
                    .screenFormat("IMAX")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(dune2)
                    .cinemaRoom(imaxRoom)
                    .showDate(date)
                    .startTime(LocalTime.of(18, 0))
                    .screenFormat("IMAX")
                    .status("open")
                    .build());

            // 2D Room 1: chiếu phim Mai
            showtimeRepository.save(Showtime.builder()
                    .movie(mai)
                    .cinemaRoom(room2D_1)
                    .showDate(date)
                    .startTime(LocalTime.of(9, 30))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(mai)
                    .cinemaRoom(room2D_1)
                    .showDate(date)
                    .startTime(LocalTime.of(13, 0))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(mai)
                    .cinemaRoom(room2D_1)
                    .showDate(date)
                    .startTime(LocalTime.of(16, 30))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(mai)
                    .cinemaRoom(room2D_1)
                    .showDate(date)
                    .startTime(LocalTime.of(20, 0))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            // 2D Room 2: chiếu Kung Fu Panda
            showtimeRepository.save(Showtime.builder()
                    .movie(kungfu)
                    .cinemaRoom(room2D_2)
                    .showDate(date)
                    .startTime(LocalTime.of(10, 30))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(kungfu)
                    .cinemaRoom(room2D_2)
                    .showDate(date)
                    .startTime(LocalTime.of(14, 30))
                    .screenFormat("2D")
                    .status("open")
                    .build());

            showtimeRepository.save(Showtime.builder()
                    .movie(kungfu)
                    .cinemaRoom(room2D_2)
                    .showDate(date)
                    .startTime(LocalTime.of(17, 30))
                    .screenFormat("2D")
                    .status("open")
                    .build());
        }

        log.info("Khởi tạo suất chiếu hoàn tất!");
    }

    private void seedFnbItems() {
        if (fnbItemRepository.count() > 0) {
            log.info("Dữ liệu bắp nước đã tồn tại.");
            return;
        }

        log.info("Khởi tạo danh mục bắp nước & combo F&B...");

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Bắp Rang Bơ Truyền Thống (L)")
                .category("popcorn")
                .description("Bắp rang thơm béo vị bơ ngọt tự nhiên cỡ lớn")
                .imageUrl("https://images.unsplash.com/photo-1578849278619-e73505e9610f")
                .basePrice(new BigDecimal("49000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Bắp Phô Mai Thượng Hạng (L)")
                .category("popcorn")
                .description("Bắp giòn phủ lớp bột phô mai hảo hạng đậm đà")
                .imageUrl("https://images.unsplash.com/photo-1585647347483-22b66260dfff")
                .basePrice(new BigDecimal("55000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Bắp Caramel Cháy (L)")
                .category("popcorn")
                .description("Bắp caramel giòn rụm thơm lừng ngọt ngào")
                .imageUrl("https://images.unsplash.com/photo-1505686994434-e3cc5abf1330")
                .basePrice(new BigDecimal("55000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Coca-Cola Tươi 32oz")
                .category("drink")
                .description("Nước ngọt Coca-Cola tươi mát lạnh giải khát")
                .imageUrl("https://images.unsplash.com/photo-1622483767028-3f66f32aef97")
                .basePrice(new BigDecimal("35000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Sprite Chanh Tươi 32oz")
                .category("drink")
                .description("Nước ngọt vị chanh Sprite sảng khoái mát lạnh")
                .imageUrl("https://images.unsplash.com/photo-1551024709-8f23befc6f87")
                .basePrice(new BigDecimal("35000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Combo Solo (1 Bắp L + 1 Nước 32oz)")
                .category("combo")
                .description("Tiết kiệm 15% - Thích hợp cho 1 người xem phim")
                .imageUrl("https://images.unsplash.com/photo-1572177812156-58036aae439c")
                .basePrice(new BigDecimal("79000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Combo Couple (1 Bắp L + 2 Nước 32oz)")
                .category("combo")
                .description("Tiết kiệm 20% - Dành cho các cặp đôi hẹn hò rạp chiếu")
                .imageUrl("https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c")
                .basePrice(new BigDecimal("109000.00"))
                .isActive(true)
                .build());

        fnbItemRepository.save(FnbItem.builder()
                .itemName("Combo Family (2 Bắp L + 4 Nước 22oz)")
                .category("combo")
                .description("Tiết kiệm 25% - Hoàn hảo cho gia đình hoặc nhóm bạn 4 người")
                .imageUrl("https://images.unsplash.com/photo-1489599849927-2ee91cede3ba")
                .basePrice(new BigDecimal("189000.00"))
                .isActive(true)
                .build());

        log.info("Khởi tạo danh mục bắp nước hoàn tất!");
    }

    private void seedSampleBookingsAndTickets() {
        if (ticketRepository.count() > 0) return;

        List<Showtime> showtimes = showtimeRepository.findAll();
        List<User> users = userRepository.findAll();
        if (showtimes.isEmpty() || users.isEmpty()) return;

        Showtime firstShowtime = showtimes.get(0);
        User customer = users.stream().filter(u -> "CUSTOMER".equals(u.getRole())).findFirst().orElse(users.get(0));

        List<Seat> roomSeats = seatRepository.findByCinemaRoomIdOrderByRowIndexAscColIndexAsc(firstShowtime.getCinemaRoom().getId());
        if (roomSeats.size() < 2) return;

        Seat seat1 = roomSeats.get(14); // Ví dụ ghế B03
        Seat seat2 = roomSeats.get(15); // Ví dụ ghế B04

        Booking booking = bookingRepository.save(Booking.builder()
                .bookingCode("BK-100001")
                .user(customer)
                .showtime(firstShowtime)
                .contactEmail(customer.getEmail())
                .contactPhone(customer.getPhone())
                .paymentMethod("VNPAY")
                .paymentStatus("paid")
                .paymentTransactionId("TXN-VNPAY-100001")
                .subtotal(new BigDecimal("180000.00"))
                .discountAmount(BigDecimal.ZERO)
                .totalAmount(new BigDecimal("180000.00"))
                .paidAt(LocalDateTime.now().minusHours(2))
                .status("confirmed")
                .build());

        ticketRepository.save(Ticket.builder()
                .booking(booking)
                .showtime(firstShowtime)
                .seat(seat1)
                .seatCode(seat1.getSeatNumber())
                .seatType(seat1.getSeatType())
                .finalPrice(new BigDecimal("90000.00"))
                .ticketCode("TK-100001-" + seat1.getSeatNumber())
                .qrCodeUrl("https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=TK-100001-" + seat1.getSeatNumber())
                .checkinStatus("unchecked")
                .build());

        ticketRepository.save(Ticket.builder()
                .booking(booking)
                .showtime(firstShowtime)
                .seat(seat2)
                .seatCode(seat2.getSeatNumber())
                .seatType(seat2.getSeatType())
                .finalPrice(new BigDecimal("90000.00"))
                .ticketCode("TK-100001-" + seat2.getSeatNumber())
                .qrCodeUrl("https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=TK-100001-" + seat2.getSeatNumber())
                .checkinStatus("unchecked")
                .build());

        log.info("Đã tạo mẫu 1 đơn đặt vé và 2 ghế đã đặt cho suất chiếu #{} để kiểm thử giao diện sơ đồ ghế!", firstShowtime.getId());
    }

        private void seedWeek3Data() {
        seedCoupons();
        seedTransactionsAndHistory();
    }

    private void seedCoupons() {
        if (couponRepository.count() > 0) {
            log.info("Dữ liệu mã giảm giá (Coupons) đã tồn tại.");
            return;
        }

        log.info("Khởi tạo danh mục mã giảm giá (Coupons) cho Tuần 3...");

        couponRepository.save(Coupon.builder()
                .code("CINEMA20")
                .type("percentage")
                .value(new BigDecimal("20.00"))
                .minOrderAmount(new BigDecimal("150000.00"))
                .maxDiscount(new BigDecimal("50000.00"))
                .usageLimit(100)
                .usedCount(1)
                .perUserLimit(2)
                .validFrom(LocalDateTime.of(2026, 1, 1, 0, 0))
                .validTo(LocalDateTime.of(2026, 12, 31, 23, 59))
                .status("active")
                .build());

        couponRepository.save(Coupon.builder()
                .code("WELCOME30K")
                .type("fixed_amount")
                .value(new BigDecimal("30000.00"))
                .minOrderAmount(new BigDecimal("100000.00"))
                .maxDiscount(new BigDecimal("30000.00"))
                .usageLimit(200)
                .usedCount(0)
                .perUserLimit(1)
                .validFrom(LocalDateTime.of(2026, 1, 1, 0, 0))
                .validTo(LocalDateTime.of(2026, 12, 31, 23, 59))
                .status("active")
                .build());

        couponRepository.save(Coupon.builder()
                .code("VIP50K")
                .type("fixed_amount")
                .value(new BigDecimal("50000.00"))
                .minOrderAmount(new BigDecimal("300000.00"))
                .maxDiscount(new BigDecimal("50000.00"))
                .usageLimit(50)
                .usedCount(0)
                .perUserLimit(3)
                .validFrom(LocalDateTime.of(2026, 1, 1, 0, 0))
                .validTo(LocalDateTime.of(2026, 12, 31, 23, 59))
                .status("active")
                .build());

        log.info("Khởi tạo mã giảm giá hoàn tất!");
    }

    private void seedTransactionsAndHistory() {
        if (paymentAttemptRepository.count() > 0) {
            log.info("Dữ liệu giao dịch thanh toán & lịch sử đơn Tuần 3 đã tồn tại.");
            return;
        }

        List<Booking> bookings = bookingRepository.findAll();
        if (bookings.isEmpty()) return;

        Booking firstBooking = bookings.get(0);
        List<FnbItem> fnbItems = fnbItemRepository.findAll();

        // Nạp mẫu bắp nước đi kèm đơn đầu tiên nếu chưa có
        if (bookingFnbRepository.count() == 0 && !fnbItems.isEmpty()) {
            FnbItem combo = fnbItems.stream()
                    .filter(i -> "combo".equalsIgnoreCase(i.getCategory()))
                    .findFirst()
                    .orElse(fnbItems.get(0));

            bookingFnbRepository.save(BookingFnb.builder()
                    .booking(firstBooking)
                    .fnbItem(combo)
                    .quantity(1)
                    .unitPrice(combo.getBasePrice())
                    .totalPrice(combo.getBasePrice())
                    .pickupStatus("unclaimed")
                    .build());
        }

        // Nạp lịch sử trạng thái đơn đặt vé
        if (bookingStatusHistoryRepository.count() == 0) {
            bookingStatusHistoryRepository.save(BookingStatusHistory.builder()
                    .booking(firstBooking)
                    .oldStatus(null)
                    .newStatus("pending")
                    .note("Khởi tạo đơn đặt vé mẫu và giữ ghế tạm thời (5 phút)")
                    .changedBy(firstBooking.getContactEmail())
                    .build());

            bookingStatusHistoryRepository.save(BookingStatusHistory.builder()
                    .booking(firstBooking)
                    .oldStatus("pending")
                    .newStatus("confirmed")
                    .note("Thanh toán thành công qua VNPAY (Số tiền: 180000.00 VNĐ, Điểm thưởng cộng: +180 điểm)")
                    .changedBy("PAYMENT_GATEWAY")
                    .build());
        }

        // Nạp giao dịch thanh toán mẫu
        paymentAttemptRepository.save(PaymentAttempt.builder()
                .booking(firstBooking)
                .paymentMethod("VNPAY")
                .transactionId(firstBooking.getPaymentTransactionId() != null ? firstBooking.getPaymentTransactionId() : "TXN-VNPAY-100001")
                .amount(firstBooking.getTotalAmount())
                .status("success")
                .gatewayResponse("{\"resultCode\":0,\"message\":\"Giao dịch thành công\"}")
                .build());

        // Nạp giao dịch tích điểm thưởng thành viên mẫu
        User user = firstBooking.getUser();
        if (user != null && loyaltyTransactionRepository.count() == 0) {
            int currentPoints = user.getLoyaltyPoints() != null ? user.getLoyaltyPoints() : 50;
            int newBalance = currentPoints + 180;
            user.setLoyaltyPoints(newBalance);
            user.setMemberTier(newBalance >= 200 ? "silver" : "bronze");
            userRepository.save(user);

            loyaltyTransactionRepository.save(LoyaltyTransaction.builder()
                    .user(user)
                    .booking(firstBooking)
                    .type("earn")
                    .points(180)
                    .balanceAfter(newBalance)
                    .description("Tích +180 điểm thưởng từ đơn đặt vé " + firstBooking.getBookingCode())
                    .build());
        }

        log.info("Khởi tạo dữ liệu mẫu Tuần 3 (Coupons, BookingFnb, BookingStatusHistory, PaymentAttempt, LoyaltyTransaction) hoàn tất!");
    }

    private void syncDefaultUsersAndPasswords() {
        // 1. Admin
        userRepository.findByEmail("admin@cinema.com").ifPresentOrElse(admin -> {
            if (!passwordEncoder.matches("Admin@123", admin.getPasswordHash())) {
                admin.setPasswordHash(passwordEncoder.encode("Admin@123"));
                admin.setRole("ADMIN");
                admin.setStatus("active");
                userRepository.save(admin);
                log.info("Đã đồng bộ lại mật khẩu BCrypt cho tài khoản admin@cinema.com");
            }
        }, () -> {
            userRepository.save(User.builder()
                    .fullName("Quản Trị Viên")
                    .email("admin@cinema.com")
                    .phone("0901234567")
                    .passwordHash(passwordEncoder.encode("Admin@123"))
                    .role("ADMIN")
                    .loyaltyPoints(1000)
                    .memberTier("platinum")
                    .status("active")
                    .build());
            log.info("Đã tạo mới tài khoản admin@cinema.com");
        });

        // 2. Staff
        userRepository.findByEmail("staff@cinema.com").ifPresentOrElse(staff -> {
            if (!passwordEncoder.matches("Staff@123", staff.getPasswordHash())) {
                staff.setPasswordHash(passwordEncoder.encode("Staff@123"));
                staff.setRole("STAFF");
                staff.setStatus("active");
                staff.setFullName("Nhân Viên Soát Vé");
                userRepository.save(staff);
                log.info("Đã đồng bộ lại mật khẩu BCrypt cho tài khoản staff@cinema.com");
            }
        }, () -> {
            userRepository.save(User.builder()
                    .fullName("Nhân Viên Soát Vé")
                    .email("staff@cinema.com")
                    .phone("0909999888")
                    .passwordHash(passwordEncoder.encode("Staff@123"))
                    .role("STAFF")
                    .loyaltyPoints(0)
                    .memberTier("bronze")
                    .status("active")
                    .build());
            log.info("Đã tạo mới tài khoản staff@cinema.com");
        });

        // 3. Customer
        userRepository.findByEmail("khachhang@gmail.com").ifPresentOrElse(cust -> {
            if (!passwordEncoder.matches("Customer@123", cust.getPasswordHash())) {
                cust.setPasswordHash(passwordEncoder.encode("Customer@123"));
                cust.setRole("CUSTOMER");
                cust.setStatus("active");
                userRepository.save(cust);
                log.info("Đã đồng bộ lại mật khẩu BCrypt cho tài khoản khachhang@gmail.com");
            }
        }, () -> {
            userRepository.save(User.builder()
                    .fullName("Nguyễn Văn A")
                    .email("khachhang@gmail.com")
                    .phone("0912345678")
                    .passwordHash(passwordEncoder.encode("Customer@123"))
                    .role("CUSTOMER")
                    .loyaltyPoints(50)
                    .memberTier("bronze")
                    .status("active")
                    .build());
            log.info("Đã tạo mới tài khoản khachhang@gmail.com");
        });
    }

    private void seedReviewAndFavoriteData() {
        seedAdditionalMoviesAndShowtimes();

        if (reviewRepository.count() > 0 && favoriteRepository.count() > 0) {
            return;
        }

        java.util.Optional<User> customerOpt = userRepository.findByEmail("khachhang@gmail.com");
        if (customerOpt.isEmpty()) {
            return;
        }
        User customer = customerOpt.get();

        java.util.List<Movie> movies = movieRepository.findAll();
        if (movies.isEmpty()) {
            return;
        }

        Movie firstMovie = movies.get(0);

        if (reviewRepository.count() == 0) {
            reviewRepository.save(Review.builder()
                    .user(customer)
                    .movie(firstMovie)
                    .rating(5)
                    .comment("Phim rất hay, nội dung sâu sắc và dàn diễn viên xuất sắc!")
                    .status("approved")
                    .build());

            if (movies.size() > 1) {
                reviewRepository.save(Review.builder()
                        .user(customer)
                        .movie(movies.get(1))
                        .rating(4)
                        .comment("Hình ảnh và âm thanh hoành tráng, rất đáng xem tại rạp!")
                        .status("approved")
                        .build());
            }
            log.info("Khởi tạo đánh giá phim mẫu hoàn tất!");
        }

        if (favoriteRepository.count() == 0) {
            favoriteRepository.save(Favorite.builder()
                    .user(customer)
                    .movie(firstMovie)
                    .build());

            if (movies.size() > 1) {
                favoriteRepository.save(Favorite.builder()
                        .user(customer)
                        .movie(movies.get(1))
                        .build());
            }
            log.info("Khởi tạo danh sách phim yêu thích mẫu hoàn tất!");
        }
    }

        private void seedAdditionalMoviesAndShowtimes() {
        List<Movie> existingMovies = movieRepository.findAll();
        List<Genre> allGenres = genreRepository.findAll();
        if (allGenres.isEmpty()) return;

        Genre hanhDong = allGenres.stream().filter(g -> "hanh-dong".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre kinhDi = allGenres.stream().filter(g -> "kinh-di".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre haiHuoc = allGenres.stream().filter(g -> "hai-huoc".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre tinhCam = allGenres.stream().filter(g -> "tinh-cam".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre sciFi = allGenres.stream().filter(g -> "khoa-hoc-vien-tuong".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre phieuLuu = allGenres.stream().filter(g -> "phieu-luu".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));
        Genre tamLy = allGenres.stream().filter(g -> "tam-ly".equals(g.getSlug())).findFirst().orElse(allGenres.get(0));

        List<Movie> newlyAddedNowShowing = new ArrayList<>();

        // 1. Godzilla x Kong: Đế Chế Mới
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("godzilla"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Godzilla x Kong: Đế Chế Mới")
                    .description("Hai siêu quái thú Godzilla và Kong buộc phải hợp sức đối đầu với một mối đe dọa khổng lồ ẩn sâu trong Trái Đất Rỗng.")
                    .durationMinutes(115)
                    .ageRating("C13")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Adam Wingard")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 3, 29))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1626814026160-2237a95fc5a0")
                    .trailerUrl("https://www.youtube.com/watch?v=lV1OOlGwExM")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(phieuLuu).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Adam Wingard").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Rebecca Hall").characterName("Dr. Ilene Andrews").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Dan Stevens").characterName("Trapper").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 2. The First Omen: Điềm Báo Của Quỷ
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("omen"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("The First Omen: Điềm Báo Của Quỷ")
                    .description("Một phụ nữ trẻ người Mỹ được gửi đến Rome để bắt đầu cuộc đời phụng sự Giáo hội, nhưng lại đối mặt với bóng tối kinh hoàng.")
                    .durationMinutes(119)
                    .ageRating("C18")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Arkasha Stevenson")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 4, 5))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1509198397868-475647b2a1e5")
                    .trailerUrl("https://www.youtube.com/watch?v=lmN1Op8ygno")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(kinhDi).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(tamLy).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Arkasha Stevenson").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Nell Tiger Free").characterName("Margaret").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Bill Nighy").characterName("Cardinal Lawrence").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 3. Poor Things
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("poor things"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Poor Things")
                    .description("Câu chuyện kỳ ảo về sự hồi sinh và hành trình khám phá thế giới đầy tự do của Bella Baxter dưới bàn tay nhà khoa học Godwin Baxter.")
                    .durationMinutes(141)
                    .ageRating("C18")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Yorgos Lanthimos")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 1, 19))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1514539079130-25950c84af65")
                    .trailerUrl("https://www.youtube.com/watch?v=RlbR5N6veqw")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(haiHuoc).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(tinhCam).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Yorgos Lanthimos").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Emma Stone").characterName("Bella Baxter").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Mark Ruffalo").characterName("Duncan Wedderburn").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 4. Oppenheimer
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("oppenheimer"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Oppenheimer")
                    .description("Chân dung nhà vật lý lý thuyết J. Robert Oppenheimer và vai trò lịch sử của ông trong Dự án Manhattan chế tạo vũ khí nguyên tử.")
                    .durationMinutes(180)
                    .ageRating("C18")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Christopher Nolan")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2023, 7, 21))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1440404653325-ab127d49abc1")
                    .trailerUrl("https://www.youtube.com/watch?v=uYPbbksJxIg")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(tamLy).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Christopher Nolan").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Cillian Murphy").characterName("J. Robert Oppenheimer").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Robert Downey Jr.").characterName("Lewis Strauss").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 5. Interstellar: Hố Tử Thần
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("interstellar"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Interstellar: Hố Tử Thần")
                    .description("Một nhóm nhà thám hiểm vũ trụ du hành xuyên qua lỗ sâu không gian nhằm tìm kiếm hành tinh mới cho sự sống của nhân loại.")
                    .durationMinutes(169)
                    .ageRating("C13")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Christopher Nolan")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 4, 12))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1451187580459-43490279c0fa")
                    .trailerUrl("https://www.youtube.com/watch?v=zSWdZVtXT7E")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(phieuLuu).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Christopher Nolan").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Matthew McConaughey").characterName("Cooper").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Anne Hathaway").characterName("Brand").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 6. The Batman
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("batman"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("The Batman: Vạch Trần Sự Thật")
                    .description("Khi kẻ sát nhân hàng loạt Riddler gieo rắc nỗi kinh hoàng cho giới tinh hoa Gotham, Batman phải điều tra những bí mật đen tối nhất của thành phố.")
                    .durationMinutes(176)
                    .ageRating("C16")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Matt Reeves")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 3, 15))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1509347528160-9a9e33742cdb")
                    .trailerUrl("https://www.youtube.com/watch?v=mqqft2x_Aa4")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(tamLy).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Matt Reeves").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Robert Pattinson").characterName("Bruce Wayne / Batman").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Zoë Kravitz").characterName("Selina Kyle").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 7. John Wick: Phần 4
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("john wick"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("John Wick: Phần 4")
                    .description("John Wick khám phá ra con đường đánh bại Hội Tối Cao, nhưng trước hết anh phải đối mặt với một kẻ thù mới có liên minh hùng mạnh trên toàn cầu.")
                    .durationMinutes(169)
                    .ageRating("C18")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Chad Stahelski")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 2, 24))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1534447677768-be436bb09401")
                    .trailerUrl("https://www.youtube.com/watch?v=qEVUtrk8_B4")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(phieuLuu).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Chad Stahelski").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Keanu Reeves").characterName("John Wick").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Donnie Yen").characterName("Caine").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 8. Spider-Man: No Way Home
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("spider-man"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Spider-Man: No Way Home")
                    .description("Khi danh tính Người Nhện bị tiết lộ, Peter Parker nhờ Doctor Strange giúp đỡ nhưng vô tình mở ra vết nứt Đa Vũ Trụ đầy nguy hiểm.")
                    .durationMinutes(148)
                    .ageRating("C13")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Jon Watts")
                    .status("now_showing")
                    .releaseDate(LocalDate.of(2024, 3, 20))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1635805737707-575885ab0820")
                    .trailerUrl("https://www.youtube.com/watch?v=JfVOs4VSpmA")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(phieuLuu).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Jon Watts").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Tom Holland").characterName("Peter Parker").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Zendaya").characterName("MJ").displayOrder(3).build());
            newlyAddedNowShowing.add(m);
        }

        // 9. Argylle: Siêu Điệp Viên (Coming Soon)
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("argylle"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Argylle: Siêu Điệp Viên")
                    .description("Một nữ nhà văn viết tiểu thuyết điệp viên bất ngờ phát hiện cốt truyện trong sách của cô đang diễn ra ngoài đời thực.")
                    .durationMinutes(139)
                    .ageRating("C16")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Matthew Vaughn")
                    .status("coming_soon")
                    .releaseDate(LocalDate.of(2026, 11, 15))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c")
                    .trailerUrl("https://www.youtube.com/watch?v=7mGu9XyNz2I")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(haiHuoc).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Matthew Vaughn").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Henry Cavill").characterName("Argylle").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Bryce Dallas Howard").characterName("Elly Conway").displayOrder(3).build());
        }

        // 10. The Marvels (Coming Soon)
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("marvels"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("The Marvels")
                    .description("Carol Danvers, Kamala Khan và Monica Rambeau buộc phải hợp tác khi sức mạnh ánh sáng của họ bị vướng vào nhau.")
                    .durationMinutes(105)
                    .ageRating("C13")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Nia DaCosta")
                    .status("coming_soon")
                    .releaseDate(LocalDate.of(2026, 11, 28))
                    .endDate(LocalDate.of(2026, 12, 31))
                    .posterUrl("https://images.unsplash.com/photo-1612036782180-6f0b6cd846fe")
                    .trailerUrl("https://www.youtube.com/watch?v=wS_qbDztgVY")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Nia DaCosta").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Brie Larson").characterName("Captain Marvel").displayOrder(2).build());
        }

        // 11. Deadpool & Wolverine (Coming Soon)
        if (existingMovies.stream().noneMatch(m -> m.getTitle().toLowerCase().contains("deadpool"))) {
            Movie m = movieRepository.save(Movie.builder()
                    .title("Deadpool & Wolverine")
                    .description("Wade Wilson tái xuất cùng Wolverine trong một nhiệm vụ xoay chuyển toàn bộ lịch sử Đa Vũ Trụ Điện Ảnh Marvel.")
                    .durationMinutes(128)
                    .ageRating("C18")
                    .language("Tiếng Anh - Phụ đề Tiếng Việt")
                    .director("Shawn Levy")
                    .status("coming_soon")
                    .releaseDate(LocalDate.of(2026, 12, 10))
                    .endDate(LocalDate.of(2027, 3, 31))
                    .posterUrl("https://images.unsplash.com/photo-1608889175123-8ee362201f81")
                    .trailerUrl("https://www.youtube.com/watch?v=73_1biulkYk")
                    .build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(hanhDong).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(haiHuoc).build());
            movieGenreRepository.save(MovieGenre.builder().movie(m).genre(sciFi).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("director").personName("Shawn Levy").displayOrder(1).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Ryan Reynolds").characterName("Deadpool").displayOrder(2).build());
            movieCastRepository.save(MovieCast.builder().movie(m).roleType("actor").personName("Hugh Jackman").characterName("Wolverine").displayOrder(3).build());
        }

        // Tự động tạo lịch chiếu (Showtimes) cho các phim đang chiếu mới bổ sung
        if (!newlyAddedNowShowing.isEmpty()) {
            List<CinemaRoom> rooms = cinemaRoomRepository.findAll();
            if (rooms.size() >= 4) {
                LocalDate baseDate = LocalDate.now();
                LocalTime[] slots = new LocalTime[] {
                        LocalTime.of(9, 15),
                        LocalTime.of(13, 30),
                        LocalTime.of(17, 15),
                        LocalTime.of(20, 45)
                };
                for (int day = 0; day <= 1; day++) {
                    LocalDate d = baseDate.plusDays(day);
                    int idx = 0;
                    for (Movie mv : newlyAddedNowShowing) {
                        CinemaRoom targetRoom = rooms.get(3 + (idx % (rooms.size() - 3)));
                        LocalTime slot = slots[idx % slots.length];
                        String fmt = "3D".equalsIgnoreCase(targetRoom.getRoomType()) ? "3D" : "2D";
                        showtimeRepository.save(Showtime.builder()
                                .movie(mv)
                                .cinemaRoom(targetRoom)
                                .showDate(d)
                                .startTime(slot)
                                .screenFormat(fmt)
                                .status("open")
                                .build());
                        idx++;
                    }
                }
            }
            log.info("Đã tự động bổ sung {} bộ phim bom tấn mới kèm diễn viên & suất chiếu vào MySQL!", newlyAddedNowShowing.size());
        }
    }

    private void seedLuckyWheelPrizes() {
        if (luckyWheelPrizeRepository.count() > 0) {
            return;
        }
        luckyWheelPrizeRepository.saveAll(List.of(
                LuckyWheelPrize.builder().slotIndex(0).name("50 Điểm Thưởng").prizeType("POINTS").prizeValue(50).probabilityWeight(70).color("#10b981").icon("sparkles").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(1).name("Voucher Giảm 20K").prizeType("COUPON").prizeValue(20000).probabilityWeight(8).color("#ec4899").icon("ticket").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(2).name("Combo Bắp Rang").prizeType("FNB").prizeValue(0).probabilityWeight(7).color("#f59e0b").icon("popcorn").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(3).name("May Mắn Lần Sau").prizeType("NO_PRIZE").prizeValue(0).probabilityWeight(5).color("#64748b").icon("smile").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(4).name("100 Điểm Thưởng").prizeType("POINTS").prizeValue(100).probabilityWeight(4).color("#8b5cf6").icon("flame").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(5).name("Voucher Giảm 50K").prizeType("COUPON").prizeValue(50000).probabilityWeight(3).color("#06b6d4").icon("gift").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(6).name("Hoàn 200 Điểm").prizeType("POINTS").prizeValue(200).probabilityWeight(2).color("#3b82f6").icon("coins").isActive(true).build(),
                LuckyWheelPrize.builder().slotIndex(7).name("JACKPOT 1000 PTS").prizeType("POINTS").prizeValue(1000).probabilityWeight(1).color("#e11d48").icon("crown").isActive(true).build()
        ));
        log.info("Đã khởi tạo 8 giải thưởng Vòng Quay May Mắn CineWheel.");
    }
}