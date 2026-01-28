import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex04 {
    public static void main(String[] args) {

        String cardID = "TV202312345";

        String regex = "^TV\\d{4}\\d{5}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cardID);

        if (matcher.matches()) {
            System.out.println("Mã thẻ hợp lệ!");
        } else {
            // Thông báo lỗi chi tiết
            if (!cardID.startsWith("TV")) {
                System.out.println("Thiếu tiền tố TV");
            }
            else if (!cardID.substring(2, 6).matches("\\d{4}")) {
                System.out.println("Năm không hợp lệ");
            }
            else {
                System.out.println("Mã thẻ không đúng định dạng");
            }
        }
    }
}
