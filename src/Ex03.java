public class Ex03 {
    public static void main(String[] args) {

        // 1. Danh sách giao dịch mượn sách
        String[] transactions = {
                "BK001-20/01",
                "BK005-21/01",
                "BK099-22/01"
        };

       // dùng string builder
        long startSB = System.currentTimeMillis();

        StringBuilder reportSB = new StringBuilder();
        reportSB.append("--- BÁO CÁO MƯỢN SÁCH ---\n");
        reportSB.append("Ngày tạo: 24/01/2026\n");

        for (int i = 0; i < transactions.length; i++) {
            reportSB.append("Giao dịch: ");
            reportSB.append(transactions[i]);
            reportSB.append("\n");
        }

        long endSB = System.currentTimeMillis();
        long timeSB = endSB - startSB;

       // dùng string
        long startStr = System.currentTimeMillis();

        String reportStr = "";
        reportStr = reportStr + "--- BÁO CÁO MƯỢN SÁCH ---\n";
        reportStr = reportStr + "Ngày tạo: 24/01/2026\n";

        for (int i = 0; i < transactions.length; i++) {
            reportStr = reportStr + "Giao dịch: " + transactions[i] + "\n";
        }

        long endStr = System.currentTimeMillis();
        long timeStr = endStr - startStr;

       // in kết quả
        System.out.println(reportSB.toString());

        System.out.println("Số thời gian thực thi đối với StringBuilder: " + timeSB);
        System.out.println("Số thời gian thực thi đối với String: " + timeStr);
    }
}
