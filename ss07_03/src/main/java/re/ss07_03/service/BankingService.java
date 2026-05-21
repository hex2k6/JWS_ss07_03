package re.ss07_03.service;

import org.springframework.stereotype.Service;
import re.ss07_03.annotation.RequiresOTP;

@Service
public class BankingService {

    @RequiresOTP
    public String withdraw(
            double amount,
            String otp
    ) {

        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(
            String toUser,
            double amount,
            String otp
    ) {

        return "Chuyển khoản thành công";
    }

    public String getBalance() {

        return "Số dư hiện tại: 50.000.000 VNĐ";
    }
}