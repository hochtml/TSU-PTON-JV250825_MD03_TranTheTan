package Mennus;

import Entity.Degrees;
import Sevies.DegreeSevies;

import java.time.LocalDateTime;
import java.util.Scanner;

public class DegreeMgMenu {
    public void load() throws Exception {
        int choice;
        Scanner sc =  new Scanner(System.in);
        DegreeSevies ds = new DegreeSevies();
        do {
            System.out.println("1. Danh sách các bằng cấp");
            System.out.println("2. Thêm mới một bằng cấp");
            System.out.println("3. Cập nhật bằng cấp");
            System.out.println("4. Xóa bằng cấp");
            System.out.println("5. Tìm kiếm bằng cấp theo tên");
            System.out.println("6. Thoát");

            System.out.println("Lựa chọn của bạn là :");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    ds.displayList();
                    break;
                case 2 :
                    System.out.print("Tên bằng: ");
                    String name = sc.nextLine();

                    System.out.print("Mã NV: ");
                    String emp = sc.nextLine();

                    System.out.print("Ngày (yyyy-MM-dd HH:mm:ss): ");
                    String date = sc.nextLine();

                    System.out.print("Trường: ");
                    String school = sc.nextLine();

                    System.out.print("Năm: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Xếp loại: ");
                    String type = sc.nextLine();

                    Degrees d = new Degrees(0, name, emp, date, school, year, type);;
                    break;
                case 3 :
                    break;
                case 4 :
                    System.out.print("Nhập ID cần xóa: ");
                    int id = sc.nextInt();
                    ds.delete(id);
                    break;
                case 5 :
                    System.out.print("Nhập tên cần tìm: ");
                    String key = sc.nextLine();
                    ds.search(key);
                    break;
                case 6 :
                    System.out.println("Thoát chương trình!");
                default:
                    System.out.println("Lựa chọn của bạn không đúng !!");
            }

        }while (choice!=6);
    }
}
