# Phân tích bài toán bảo mật OTP

## Input / Output

### Input
- amount: số tiền giao dịch
- toUser: người nhận tiền
- otp: mã OTP xác thực

### Output
- Thành công:
    - "Rút tiền thành công"
    - "Chuyển khoản thành công"
    - "Số dư hiện tại"

- Thất bại:
    - OTP null hoặc rỗng
    - OTP sai

## Tại sao dùng Custom Annotation?

Nếu dùng Pointcut theo tên hàm:

```java
execution(* *withdraw(..))
execution(* *transfer(..))
sẽ phụ thuộc vào tên method, khó mở rộng và dễ lỗi khi đổi tên hàm.

Dùng:

@RequiresOTP
để đánh dấu các hàm cần OTP sẽ tối ưu hơn vì:

Không phụ thuộc tên hàm

Dễ mở rộng

Dễ bảo trì

Chỉ cần thêm annotation là tự áp dụng bảo mật

Giúp tách logic OTP khỏi business logic và tránh lặp code.