import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // tạo mẫu như đề bài
        String description = "Sách giáo khoa Toán lớp 12, Kệ: A1-102, tình trạng mới";
        // từ khóa muốn kiểm tra tồn tại hay không là "Kệ"
        // tạo một biến chứa từ khóa
        String keyword = "Kệ";
        // sử dụng hàm contains để kiểm tra
        if (description.contains(keyword)) {
            System.out.println("Mô tả có chứa từ khóa: " + keyword);
            // sau khi tìm thấy thì in ra thông tin của kệ A1-102
            // sử dụng hàm indexOf để tìm vị trí của từ khóa
            int index = description.indexOf(keyword);
            // từ vị trí tìm được, ta sẽ cắt chuỗi từ vị trí đó đến
            // vị trí dấu phẩy tiếp theo để lấy thông tin kệ
            int commaIndex = description.indexOf(",", index);
            String shelfInfo;
            if (commaIndex != -1) {
                shelfInfo = description.substring(index, commaIndex).trim();
            }
            // sau đó thay từ kệ thành "Vị trí lưu trữ"
            else {
                shelfInfo = description.substring(index).trim();
            }
            shelfInfo = shelfInfo.replace("Kệ", "Vị trí lưu trữ");
            System.out.println(shelfInfo);
            // in lại ra thông tin đầy đủ của mô tả sau khi thay thế
            String updatedDescription = description.replace("Kệ", "Vị trí lưu trữ");
            System.out.println("Mô tả mới: " + updatedDescription);
        } else {
            System.out.println("Mô tả không chứa từ khóa: " + keyword);
        }
        sc.close();
    }
}
