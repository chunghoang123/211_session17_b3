Phần 1 – Phân tích logic: @Secured hay @PreAuthorize
Kết luận

Trong trường hợp này nên dùng @PreAuthorize

Giải thích
@Secured
Chỉ kiểm tra role đơn giản
Ví dụ: ROLE_PO, ROLE_SM
Không truy cập được:
tham số method (taskId)
dữ liệu từ service (taskService)
logic nghiệp vụ
3
Hạn chế:

Không đủ để xử lý điều kiện “chỉ người tạo task mới được xóa”
Không phù hợp với logic phụ thuộc dữ liệu
@PreAuthorize
Dùng Spring Expression Language (SpEL)
Có thể:
đọc tham số method (#taskId)
đọc user đang đăng nhập (authentication.name)
gọi bean service (@taskService)

Ưu điểm:

Linh hoạt
Hỗ trợ logic nghiệp vụ phức tạp
Phù hợp hệ thống phân quyền theo dữ liệu (ABAC)
Lý do chọn @PreAuthorize

Yêu cầu bài có logic:

kiểm tra người tạo task
kiểm tra owner theo taskId
kiểm tra quyền theo dữ liệu trong hệ thống

=> Đây là logic động theo dữ liệu, nên bắt buộc dùng @PreAuthorize