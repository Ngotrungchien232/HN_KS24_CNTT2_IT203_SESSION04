import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Ex05 {
    public static void main(String[] args) {

        String logLine =
                "2024-05-20 | User: NguyenVanA | Action: BORROW | BookID: BK12345";

        String regex =
                "(\\d{4}-\\d{2}-\\d{2}) \\| User: (\\w+) \\| Action: (BORROW|RETURN) \\| BookID: (BK\\d+)";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(logLine);

        int borrowCount = 0;
        int returnCount = 0;

        if (matcher.find()) {

            // 1. Tách dữ liệu bằng group
            String date = matcher.group(1);
            String user = matcher.group(2);
            String action = matcher.group(3);
            String bookID = matcher.group(4);

            // 2. Lưu vào biến riêng & in ra
            System.out.println("Ngày: " + date);
            System.out.println("Người dùng: " + user);
            System.out.println("Hành động: " + action);
            System.out.println("Mã sách: " + bookID);

            // 3. Thống kê hành động
            if (action.equals("BORROW")) {
                borrowCount++;
            } else if (action.equals("RETURN")) {
                returnCount++;
            }
        }

        System.out.println("\nThống kê:");
        System.out.println("Số lần BORROW: " + borrowCount);
        System.out.println("Số lần RETURN: " + returnCount);
    }
}
