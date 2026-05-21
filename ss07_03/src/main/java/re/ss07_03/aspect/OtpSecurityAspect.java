package re.ss07_03.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(re.ss07_01.annotation.RequiresOTP)")
    public Object verifyOtp(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }

        // Chặn OTP null
        if (otp == null) {
            throw new RuntimeException(
                    "OTP không được để null"
            );
        }

        // Chặn OTP rỗng
        if (otp.trim().isEmpty()) {
            throw new RuntimeException(
                    "OTP không được để trống"
            );
        }

        // Giả lập OTP đúng
        if (!otp.equals("123456")) {
            throw new RuntimeException(
                    "OTP không hợp lệ"
            );
        }

        return joinPoint.proceed();
    }
}