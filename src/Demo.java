import java.util.regex.Pattern;

public class Demo {
    // phần 2 chuẩn hóa chuỗi
    public static String formatText(String input) {
        input = input.trim();
        String[] words = input.split("\\s+");

        String result = "";
        for (String word : words) {
            result += word.substring(0, 1).toUpperCase()
                    + word.substring(1).toLowerCase() + " ";
        }
        return result.trim();
    }

    // phần 3 tạo trích dẫn
    public static String buildCitation(String bookID, String title,
                                       String author, String year) {

        StringBuilder sb = new StringBuilder();
        sb.append(bookID).append(" - ");
        sb.append(title).append(" - ");
        sb.append(author).append(" (");
        sb.append(year).append(")");

        return sb.toString();
    }

    public static void main(String[] args) {

        // dữ liệu nhập
        String bookID = "LIB-2024-S";
        String isbn = "0123456789";
        String year = "2023";
        String rawTitle = " lập trình jaVa căn bản ";
        String rawAuthor = " ngUyễN vĂn a ";

        // ===== PHẦN 1: Regex =====
        boolean validBookID = bookID.matches("LIB-\\d{4}-S");
        boolean validISBN = isbn.matches("\\d{10}");
        boolean validYear = year.matches("\\d{4}")
                && Integer.parseInt(year) <= 2026;

        System.out.println("--- KẾT QUẢ KIỂM CHUẨN ---");
        System.out.println("Mã sách chuẩn: " + validBookID);
        System.out.println("ISBN-10: " + validISBN);
        System.out.println("Năm XB: " + validYear);

        // ===== PHẦN 2: Chuẩn hóa =====
        String title = formatText(rawTitle);
        String author = formatText(rawAuthor);

        System.out.println("Tên sách: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println("Năm XB: " + year);

        // ===== PHẦN 3: Trích dẫn =====
        String citation = buildCitation(bookID, title, author, year);
        System.out.println("Trích dẫn: " + citation);
    }
}
