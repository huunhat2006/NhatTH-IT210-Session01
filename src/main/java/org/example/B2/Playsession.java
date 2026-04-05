package org.example.B2;

import org.springframework.stereotype.Component;

@Component
public class Playsession {
//    đoạn code lỗi
    private double playTime = 0;

    public void addTime(double time) {
        this.playTime += time;
    }
}

// giải thích
//- Bean mặc định có scope là Singleton
//- chỉ tồn tại 1 instance của PlaySession trong toàn bộ hệ thống
//- nhiều người chơi cùng sử dụng PlaySession thì sẽ bị lỗi vì playTime sẽ bị ghi đè lên nhau
