public class Kho extends KhoBase {
    public Kho () {
        super();
    }

    @Override
    public void hienThiThongTinKho () {
        System.out.println("--- KHO CUA NONG TRAI ---");

        System.out.println("--- Danh sach sinh vat ---");
        if (danhSachSinhVatNongTrai.isEmpty()) {
            System.out.println("Chua co sinh vat nao.");
        }

        for (SinhVatNongTrai sinhVat : danhSachSinhVatNongTrai) {
            System.out.println(" " + sinhVat.toString());
        }

        System.out.println("--- Danh sach nguyen lieu thu hoach ---");
        if (danhSachNguyenLieuThuHoach.isEmpty()) {
            System.out.println("Chua co nguyen lieu thu hoach nao.");
        }

        for (NguyenLieuThuHoach nguyenLieu : danhSachNguyenLieuThuHoach) {
            System.out.println(" " + nguyenLieu.toString());
        }
    }
}