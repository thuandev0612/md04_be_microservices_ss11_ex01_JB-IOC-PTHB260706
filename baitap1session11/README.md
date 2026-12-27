# Bài 1 Session 11 – Cache danh mục thuốc

Spring Boot dùng `@Cacheable(value = "medicines", key = "#id")` trong [MedicineService](src/main/java/com/example/pharmacy/MedicineService.java). Khi chưa có key, ứng dụng truy vấn PostgreSQL rồi lưu kết quả dạng byte vào Redis trong 10 phút.

## Chạy thử

1. Trên máy đã thiết lập, chạy `.\start-local.ps1` để mở PostgreSQL và Redis. Trên máy khác, tạo database `medicine_db`, chỉnh thông tin kết nối trong [application.properties](src/main/resources/application.properties) và chạy Redis ở cổng 6379.
2. Mở project Gradle trong IntelliJ với JDK 21 rồi chạy `PharmacyApplication`. File [schema.sql](src/main/resources/schema.sql) tự tạo bảng và thêm hai thuốc mẫu.
3. Mở [GET /api/v1/medicines/1](http://127.0.0.1:8080/api/v1/medicines/1) hai lần và xem console. Muốn thử lại từ đầu, dùng `redis-cli DEL medicines::1` để xóa riêng key của thuốc số 1.

## Kết quả trên máy cục bộ

| Lượt gọi khi ứng dụng đã chạy ổn định | Số câu SELECT | Thời gian |
| --- | ---: | ---: |
| Lần 1, chưa có key | 1 | 8,414 ms |
| Lần 2, có key `medicines::1` | 0 | 6,441 ms |

Hai lần đều trả về `{"id":1,"name":"Paracetamol","price":10000.00}`. Ở lượt đo đầu khi vừa khởi động, lần đọc cache mất 16,748 ms. Thời gian thay đổi theo trạng thái máy.
