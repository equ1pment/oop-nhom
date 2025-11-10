public class KhoNguoiMua extends KhoBase {

    public KhoNguoiMua () {
        super();
    }

    @Override
    public void hienThiThongTinKho() {
        System.out.println("--- KHO CUA NGUOI MUA ---");

        System.out.println("--- Danh sach sinh vat ---");
        if (danhSachSinhVatNongTrai.isEmpty()) {
            System.out.println("Chua co sinh vat nao.");
        }

        for(SinhVatNongTrai sinhVat : danhSachSinhVatNongTrai) {
            System.out.println(" " + sinhVat.toString());
        }

        System.out.println("--- Danh sach nguyen lieu thu hoach");
        if (danhSachNguyenLieuThuHoach.isEmpty()) {
            System.out.println("Chua co nguyen lieu thu hoach nao.");
        }

        for (NguyenLieuThuHoach nguyenLieu : danhSachNguyenLieuThuHoach) {
            System.out.println(" " + nguyenLieu.toString());
        }

        System.out.println("---------------");
        System.out.println("Tong tien: " + tinhTongSoTien() + " VND");
        System.out.println("---------------");
    }

    public void thanhToan () {
        System.out.println("Bat dau qua trinh thanh toan...");

        hienThiThongTinKho();

        long tongTien = tinhTongSoTien();

        if (tongTien == 0) {
            System.out.println("Gio hang rong, khong co gi de thanh toan.");
            return;
        }

        System.out.println("Tong hoa don cua ban la: " + tongTien + " VND");

        xoaTatCa();
    }
}