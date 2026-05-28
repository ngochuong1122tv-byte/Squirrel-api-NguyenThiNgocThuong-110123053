package com.example;

public class App {
    public static String giaiPhuongTrinhBac1(double a, double b) {
        if (a == 0) {
            if (b == 0) {
                return "VSN"; // Vô số nghiệm
            } else {
                return "VN";  // Vô nghiệm
            }
        } else {
            return "CN";      // Có nghiệm
        }
    }

    public static void main(String[] args) {
        System.out.println("Kết quả test mẫu (a=2, b=4): " + giaiPhuongTrinhBac1(2, 4));
    }
}