
## 1. Lost update - mọi field của QUANAO và LOAIQUANAO
- Dùng cột `VERSION_NO`.
- Khi mở form sửa, web giữ lại `versionNo` hiện tại của bản ghi.
- Procedure `SP_SUA_QUANAO` và `SP_SUA_LOAIQUANAO` chỉ update khi `VERSION_NO` trong DB khớp với `versionNo` từ form.
- Nếu không khớp, procedure phát sinh lỗi Oracle:
  - `ORA-20041` cho QUANAO
  - `ORA-20031` cho LOAIQUANAO

## 2. Non-repeatable read - mọi field trên web
- Dùng cột `UPDATED_AT` và trigger tự cập nhật thời gian sửa.
- Khi người dùng tải lại danh sách mà `MAX(UPDATED_AT)` mới hơn lần xem trước, web hiển thị thông báo dữ liệu vừa được cập nhật.
- Dữ liệu mới vẫn được hiển thị bình thường, phù hợp với hành vi thực tế của web.

## 3. Phantom read - bảng QUANAO
- Ở trang có bộ lọc theo loại quần áo, web lưu lại `categoryId` và số dòng của lần xem trước.
- Nếu người dùng tải lại đúng bộ lọc mà số dòng thay đổi, web hiển thị thông báo kết quả lọc vừa có thêm / bớt bản ghi.
- Bộ dữ liệu mới vẫn được hiển thị bình thường.
