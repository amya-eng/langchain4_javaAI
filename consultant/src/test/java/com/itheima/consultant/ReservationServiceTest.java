package com.itheima.consultant;

import com.itheima.consultant.pojo.Reservation;
import com.itheima.consultant.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@SpringBootTest
public class ReservationServiceTest {
    @Autowired
    private ReservationService reservationService;

    //测试添加
    @Test
    // @Transactional: 即便添加成功，数据库也默认回滚test
    void testInsert() {
        try {
            Reservation reservation = new Reservation(null, "小王", "男", "13888888888", LocalDateTime.now(), "北京", 555);
            reservationService.insert(reservation);
            System.out.println("预约添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("预约添加失败: " + e.getMessage());
        }
    }

    //测试查询
    @Test
    @Transactional
    void testFindByPhone() {
        try {
            String phone = "13888888888";
            Reservation reservation = reservationService.findByPhone(phone);
            if (reservation != null) {
                System.out.println("查询到预约信息: " + reservation);
            } else {
                System.out.println("未找到对应预约信息");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("查询预约失败: " + e.getMessage());
        }
    }
}
