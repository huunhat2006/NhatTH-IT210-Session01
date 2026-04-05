package org.example.B1;

public class RechargeService {
    private PaymentGateway gateway;

//    đoạn code bị lỗi
    public RechargeService() {
        this.gateway = new InternalPaymentGateway();
    }

    public void processRecharge(String username, double amount) {
        gateway.pay(amount);
        System.out.println("Nạp " + amount + " cho " + username);
    }
}

// giải thích
//- RechargeService đang phụ thuộc vào InternalPaymentGateway
//nếu muốn thêm các phương thức thanh toán thì phải sửa code
//- object khong cần tự tạo dependency, dependency phải inject từ bên ngoài