package org.example.B4;

import org.example.B4.Impl.EmailSender;
import org.example.B4.Impl.SmsSender;
import org.springframework.stereotype.Service;

//Cach1: Constructor Injection (CI)
@Service
public class NotificationService {

    private final EmailSender emailSender;
    private final SmsSender smsSender;

    public NotificationService(EmailSender emailSender, SmsSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }
//    bay du lieu
    public void notifyUser(String message) {
        try {
            smsSender.send(message);
        } catch (Exception e) {
            emailSender.send(message);
        }
    }
}

//Cach2: Field Injection (FI)
//
//@Service
//public class NotificationService {
//
//    @Autowired
//    private EmailSender emailSender;
//
//    @Autowired
//    private SmsSender smsSender;
//}


//bang so sanh
//-----------------------------------------------------------------------------------------------
//|  Tieu chí               |  Constructor Injection (CI)            | Field Injection (FI)     |
//|-------------------------|----------------------------------------|---------------------------
//|Tính rõ ràng             |Rõ dependency ngay khi tạo object       |Ẩn dependency             |
//|Test                     |Dễ test mock dependency                 |Khó test mock dependency  |
//|Immutability             |Dùng final được                         |Không dùng được           |
//|An toàn runtime          |Thiếu dependency gây lỗi                |Có thể null               |
//|Best Practice Spring     |Khuyến nghị dùng                        |Không khuyến khích        |
//|Flexibility (optional)   |Cứng hơn                                |Linh hoạt                 |
//-----------------------------------------------------------------------------------------------



