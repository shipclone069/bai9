/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class bai9 {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhap thang
        System.out.print("Nhap thang (1-12): ");
        int thang = scanner.nextInt();

        // Xac dinh so ngay trong thang
        int soNgay = 0;
        String tenThang = "";

        switch (thang) {
            case 1:
                tenThang = "Thang 1 (January)";
                soNgay = 31;
                break;
            case 2:
                tenThang = "Thang 2 (February)";
                soNgay = 28;  // Chua xet nam nhuan
                break;
            case 3:
                tenThang = "Thang 3 (March)";
                soNgay = 31;
                break;
            case 4:
                tenThang = "Thang 4 (April)";
                soNgay = 30;
                break;
            case 5:
                tenThang = "Thang 5 (May)";
                soNgay = 31;
                break;
            case 6:
                tenThang = "Thang 6 (June)";
                soNgay = 30;
                break;
            case 7:
                tenThang = "Thang 7 (July)";
                soNgay = 31;
                break;
            case 8:
                tenThang = "Thang 8 (August)";
                soNgay = 31;
                break;
            case 9:
                tenThang = "Thang 9 (September)";
                soNgay = 30;
                break;
            case 10:
                tenThang = "Thang 10 (October)";
                soNgay = 31;
                break;
            case 11:
                tenThang = "Thang 11 (November)";
                soNgay = 30;
                break;
            case 12:
                tenThang = "Thang 12 (December)";
                soNgay = 31;
                break;
            default:
                System.out.println("Thang khong hop le.");
                return;
        }

        // In ket qua
        System.out.println("Thang " + thang + " la " + tenThang + " va co " + soNgay + " ngay.");
    }
}
