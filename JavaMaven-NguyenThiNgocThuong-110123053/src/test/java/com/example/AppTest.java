package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    // 1. Kiểm thử trường hợp Có nghiệm (CN)
    @Test
    public void testCoNghiem() {
        String ketQua = App.giaiPhuongTrinhBac1(2, 4);
        assertEquals("CN", ketQua);
    }

    // 2. Kiểm thử trường hợp Vô số nghiệm (VSN)
    @Test
    public void testVoSoNghiem() {
        String ketQua = App.giaiPhuongTrinhBac1(0, 0);
        assertEquals("VSN", ketQua);
    }

    // 3. Kiểm thử trường hợp Vô nghiệm (VN)
    @Test
    public void testVoNghiem() {
        String ketQua = App.giaiPhuongTrinhBac1(0, 5);
        assertEquals("VN", ketQua);
    }
}