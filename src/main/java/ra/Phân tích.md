Phần 1: Báo cáo phân tích và Thiết kế giải pháp
Lựa chọn công cụ: Cookie hay Session?=
   Công cụ lựa chọn: Cookie.

Tại sao không dùng Session? * Vòng đời: Session (Phiên làm việc) thường kết thúc khi người dùng đóng trình duyệt hoặc hết hạn sau một thời gian ngắn (thường là 30 phút không hoạt động). Điều này vi phạm yêu cầu "nhớ thiết lập ít nhất 30 ngày kể cả khi tắt máy".

Nơi lưu trữ: Session lưu ở Server, trong khi Cookie lưu trực tiếp ở trình duyệt của khách hàng, cho phép duy trì dữ liệu lâu dài (Persistent Cookie).

Giải pháp chặn bẫy XSS
   Để ngăn chặn các đoạn mã độc JavaScript (document.cookie) đánh cắp hoặc sửa đổi dữ liệu, ta phải bật cờ HttpOnly.

Cơ chế: Khi một Cookie được đánh dấu là HttpOnly, trình duyệt sẽ cấm mọi mã Script chạy phía Client truy cập vào nó. Cookie này chỉ được đính kèm vào các yêu cầu HTTP gửi lên Server.

Bổ sung: Để tăng cường bảo mật, nên bật cờ Secure (chỉ gửi qua HTTPS) và SameSite=Strict (ngừa tấn công CSRF).