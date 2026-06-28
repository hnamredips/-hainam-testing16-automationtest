import java.util.Scanner;

public class Main {

    // --- BÀI 3: TÍNH TỔNG SỐ CHẴN ---
    public static int tinhTongSoChan(int n) {
        int tong = 0;

        for (int i = 0; i <= n; i += 2) {
            tong += i;
        }

        return tong;
    }

    // --- BÀI 4: ĐẾM SỐ TỪ TRONG CHUỖI ---
    public static int demSoTu(String chuoi) {
        if (chuoi == null || chuoi.trim().isEmpty()) {
            return 0;
        }
        String[] cacTu = chuoi.trim().split("\\s+");

        return cacTu.length;
    }

    // --- BÀI 5: IN CHỮ CÁI ĐẦU CỦA MỖI TỪ ---
    public static String inChuCaiDau(String chuoi) {
        if (chuoi == null || chuoi.trim().isEmpty()) {
            return "";
        }

        String[] cacTu = chuoi.trim().split("\\s+");
        StringBuilder ketQua = new StringBuilder();

        for (String tu : cacTu) {
            char chuCaiDau = tu.charAt(0);
            ketQua.append(Character.toUpperCase(chuCaiDau)).append(" ");
        }
        return ketQua.toString().trim();
    }

    // --- BÀI 1 - 2 sao: TÍNH THUẾ THU NHẬP CÁ NHÂN ---
    public static double tinhThueThuNhap(double thuNhap) {
        double thue = 0;
        double trieu = 1000000;

        if (thuNhap <= 5 * trieu) {
            thue = thuNhap * 0.05;
        }
        else if (thuNhap <= 10 * trieu) {
            thue = (5 * trieu * 0.05) + ((thuNhap - 5 * trieu) * 0.10);
        }
        else if (thuNhap <= 18 * trieu) {
            thue = (5 * trieu * 0.05) + (5 * trieu * 0.10) + ((thuNhap - 10 * trieu) * 0.15);
        }
        else if (thuNhap <= 32 * trieu) {
            thue = (5 * trieu * 0.05) + (5 * trieu * 0.10) + (8 * trieu * 0.15) + ((thuNhap - 18 * trieu) * 0.20);
        }
        else if (thuNhap <= 52 * trieu) {
            thue = (5 * trieu * 0.05) + (5 * trieu * 0.10) + (8 * trieu * 0.15) + (14 * trieu * 0.20) + ((thuNhap - 32 * trieu) * 0.25);
        }
        else if (thuNhap <= 80 * trieu) {
            thue = (5 * trieu * 0.05) + (5 * trieu * 0.10) + (8 * trieu * 0.15) + (14 * trieu * 0.20) + (20 * trieu * 0.25) + ((thuNhap - 52 * trieu) * 0.30);
        }
        else {
            thue = (5 * trieu * 0.05) + (5 * trieu * 0.10) + (8 * trieu * 0.15) + (14 * trieu * 0.20) + (20 * trieu * 0.25) + (28 * trieu * 0.30) + ((thuNhap - 80 * trieu) * 0.35);
        }

        return thue;
    }
    // --- BÀI 2 - 2 sao: TÍNH THUẾ THU NHẬP CÁ NHÂN ---
    public static boolean kiemTraDoiXung(String chuoi) {
        if (chuoi == null || chuoi.isEmpty()) {
            return false;
        }

        int trai = 0;
        int phai = chuoi.length() - 1;

        while (trai < phai) {
            if (chuoi.charAt(trai) != chuoi.charAt(phai)) {
                return false;
            }
            trai++;
            phai--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- BÀI 3: TÍNH TỔNG SỐ CHẴN ---
//        System.out.print("Nhập vào số nguyên dương n: ");
//        int n = scanner.nextInt();
//
//        int ketQua = tinhTongSoChan(n);
//
//        System.out.println("Tổng các số chẵn từ 0 đến " + n + " là: " + ketQua);

        // --- BÀI 4: ĐẾM SỐ TỪ TRONG CHUỖI ---
//        System.out.print("Nhập vào một chuỗi: ");
//        String chuoi = scanner.nextLine();
//
//        int soTu = demSoTu(chuoi);
//        System.out.println("Số từ trong chuỗi là: " + soTu);

        // --- BÀI 5: IN CHỮ CÁI ĐẦU CỦA MỖI TỪ ---
//        System.out.print("Nhập vào một chuỗi: ");
//
//        String chuoi = scanner.nextLine();
//
//        String ketQua = inChuCaiDau(chuoi);
//        System.out.println("Kết quả: \"" + ketQua + "\"");

        // --- BÀI 1 - 2 sao: TÍNH THUẾ THU NHẬP CÁ NHÂN ---
//        System.out.print("Nhập vào thu nhập hàng năm của bạn (VNĐ): ");
//
//        double thuNhap = scanner.nextDouble();
//
//        double tienThue = tinhThueThuNhap(thuNhap);
//
//        System.out.printf("Số thuế bạn phải nộp là: %,.0f VNĐ\n", tienThue);

        // --- BÀI 2 - 2 sao: KIỂM TRA CHUỖI ĐỐI XỨNG ---
        System.out.print("Nhập vào một chuỗi cần kiểm tra: ");

        String chuoi = scanner.nextLine();

        boolean laDoiXung = kiemTraDoiXung(chuoi);
        System.out.println("Kết quả: " + laDoiXung);
    }
}