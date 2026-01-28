import java.util.Scanner;

public class Ex01 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
    // cho người dùng nhập vào tên sách, tác giả
        System.out.print("Nhập tên sách: ");
        String tenSach = sc.nextLine();
        System.out.print("Nhập tên tác giả: ");
        String tenTacGia = sc.nextLine();

        // sau đó dùng strim() để loại bỏ khoảng trắng khi nhập vào
        tenSach = tenSach.trim();
        tenTacGia = tenTacGia.trim();

        // tên sách viết hoa toàn bộ
        tenSach = tenSach.toUpperCase();

        // tên tác giả viết hoa chữ cái đầu tiên của mỗi từ
        // chuyển tất cả về chữ thường để duyệt lần lượt trước
        tenTacGia = tenTacGia.toLowerCase();

        for (int i = 0; i < tenTacGia.length(); i++) {
            if (i == 0 || tenTacGia.charAt(i - 1) == ' ') {
                tenTacGia = tenTacGia.substring(0, i) + Character.toUpperCase(tenTacGia.charAt(i)) + tenTacGia.substring(i + 1);
            } else {
                continue;
            }
        }
        System.out.println("Tên sách: " + tenSach);
        System.out.println("Tên tác giả: " + tenTacGia);
        sc.close();
    }
}
