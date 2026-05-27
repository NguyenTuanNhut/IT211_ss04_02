Phần 1 – Lý thuyết

Đồng nghiệp B đúng: nên dùng

POST /api/v1/orders

vì đang tạo mới tài nguyên (Order) và orderId được server tự sinh.

So sánh POST và PUT
Tiêu chí	POST	PUT
Mục đích	Tạo tài nguyên mới	Tạo hoặc cập nhật tài nguyên tại URI xác định
Idempotent	Không	Có
Khi gửi lại cùng request nhiều lần	Có thể tạo nhiều bản ghi mới	Kết quả cuối vẫn như nhau
Ai xác định ID	Thường server	Thường client hoặc URI xác định
Khi dùng	Tạo mới dữ liệu	Cập nhật/thay thế dữ liệu
Giải thích Idempotent

POST

Nếu gửi 2 lần:

POST /api/v1/orders

Body:

{
"customerName":"Nam",
"address":"HCM",
"productId":"P001",
"quantity":2
}

Kết quả:

Lần 1 → tạo orderId = A123
Lần 2 → tạo orderId = B456

→ tạo 2 đơn khác nhau

→ không idempotent

PUT

Ví dụ:

PUT /api/v1/orders/1001

Body:

{
"customerName":"Nam",
"address":"HCM",
"productId":"P001",
"quantity":2
}

Gửi bao nhiêu lần thì /orders/1001 vẫn là cùng một đơn hàng.

→ idempotent

Kết luận

Đồng nghiệp A sai vì:

PUT thường dùng khi đã biết tài nguyên cần cập nhật
Trong bài toán này client không biết orderId
orderId do server tự sinh

Đồng nghiệp B đúng vì:

Đang tạo mới Order
Server sinh ID
Nên dùng:
POST /api/v1/orders