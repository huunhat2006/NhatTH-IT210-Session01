package org.example.B3;

import org.example.B3.Impl.InventoryRepository;
import org.example.B3.Impl.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderFoodService {

    private final InventoryRepository inventoryRepository;
    private final UserAccountRepository userAccountRepository;

    @Autowired
    public OrderFoodService(InventoryRepository inventoryRepository, UserAccountRepository userAccountRepository) {
        this.inventoryRepository = inventoryRepository;
        this.userAccountRepository = userAccountRepository;
    }

    public String orderFood(String username, String foodName, int quantity) {
    // Nhận yeu cau gọi món
    //Kiểm tra số lượng trong kho
    //Nếu stock < quantity trả về "Hết hàng"
    //Tính tiền cần thanh toán
    //Kiểm tra số dư tài khoản
    //Nếu balance < price  trả về "Không đủ tiền"
    //Nếu hợp lệ:
    //Trừ kho
    //Trừ tiền user
    //Trả về kết quả thành công
        int stock = inventoryRepository.getStock(foodName);
        //  bẫy dữ liệu
        if (stock < quantity) {
//            output
            return "Món " + foodName + " đã hết hàng";
        }

        double price = 20000 * quantity;
        double balance = userAccountRepository.getBalance(username);
        //  bẫy dữ liệu
        if (balance < price) {
//            output
            return "Số dư không đủ";
        }

        inventoryRepository.decreaseStock(foodName, quantity);
        userAccountRepository.deductBalance(username, price);
//        output
        return "Đặt món thành công: " + foodName;
    }
}

