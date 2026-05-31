# Rental Shop Web - xử lý đồng thời cho web
- CRUD `QUANAO` và `LOAIQUANAO` gọi stored procedure trong Oracle.
- Chống **lost update cho mọi field** bằng cột `VERSION_NO` trên `QUANAO` và `LOAIQUANAO`.
- Phát hiện dữ liệu vừa thay đổi trên web bằng `UPDATED_AT` để hỗ trợ demo:
  - **non-repeatable read**: báo dữ liệu vừa được cập nhật khi tải lại danh sách.
  - **phantom read**: khi đang lọc quần áo, nếu số dòng thay đổi thì báo kết quả lọc vừa có thêm / bớt bản ghi.


## Cách cài đặt và chạy source

## 1 Yêu cầu môi trường
- JDK 21 hoặc 25 (hiện tại: 25.0.1)
- Maven 3.6.3+ (hiện tại 3.9.14)
- Oracle Database (ví dụ Oracle XE / Oracle 21c)

## 2 Sửa file:
- `src/main/resources/application.properties`

Ví dụ:
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XE
spring.datasource.username=TEN_USER_MOI
spring.datasource.password=MAT_KHAU_MOI
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

hiện tại:
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XE
spring.datasource.username=traihqtv2
spring.datasource.password=1234567
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

## 3 Chạy project
Mở Oracle (start listener nếu chưa)

```bash
mvn clean spring-boot:run
```
Sau đó mở trình duyệt:
```text
http://localhost:8080

## Tài khoản seed sẵn
- `staff / 123456`
- `staff2 / 123456`
- `customer / 123456`

sử dụng bản database mới nhất QLCHChoThue2_final


netstat -ano | findstr :8080

taskkill /PID 12345 /F