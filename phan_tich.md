# Phân tích bài 4 - So sánh chiến lược xử lý ngoại lệ

## Bảng so sánh `@RestControllerAdvice` và `@AfterThrowing`

| Tiêu chí | `@RestControllerAdvice` | `@AfterThrowing` |
|---|---|---|
| Phạm vi hoạt động | Tầng Web/API (controller), xử lý exception khi trả HTTP response | Tầng service hoặc mọi pointcut được chỉ định, chạy khi method ném exception |
| Can thiệp cấu trúc JSON trả về | Mạnh: chủ động map exception -> mã HTTP + body JSON chuẩn | Không phù hợp để dựng response HTTP vì không trực tiếp điều khiển body/status |
| Khả năng ghi log ngầm | Có thể log, nhưng mục tiêu chính là chuẩn hóa phản hồi cho client | Rất phù hợp để audit log ngầm, ghi chi tiết stack trace mà không lộ ra ngoài |
| Mức độ tách biệt concern | Tách riêng xử lý lỗi API khỏi controller/service | Tách riêng hành vi giám sát lỗi khỏi logic nghiệp vụ |
| Rủi ro lộ thông tin nhạy cảm | Thấp nếu chỉ trả message đã kiểm soát | Thấp, vì log nội bộ không trả thẳng ra client |

## Lựa chọn cho bài toán

- Dùng **`@RestControllerAdvice`** để xử lý HTTP response chuẩn hóa JSON lỗi: `{"status":404,"message":"Không tìm thấy"}`.
- Dùng **`@AfterThrowing`** để audit log ở tầng service: ghi chi tiết exception (kể cả stack trace) vào file nội bộ.

## Kết luận

Hai công cụ không thay thế nhau mà bổ sung cho nhau:
- `@RestControllerAdvice`: tối ưu cho trải nghiệm API và bảo mật dữ liệu trả ra ngoài.
- `@AfterThrowing`: tối ưu cho giám sát, truy vết và debug nội bộ.

