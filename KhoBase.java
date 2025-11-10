import java.util.ArrayList;
import java.util.List;

public  abstract class KhoBase {
    protected List<SinhVatNongTrai> danhSachSinhVatNongTrai;
    protected List<NguyenLieuThuHoach> danhSachNguyenLieuThuHoach;

    public KhoBase () {
        // Khởi tạo ban đầu danh sách bằng ArrayList để tránh xung đột
        this.danhSachSinhVatNongTrai = new ArrayList<>();
        this.danhSachNguyenLieuThuHoach = new ArrayList<>();
    }

    public void themSinhVat (SinhVatNongTrai sinhVat) {
        this.danhSachSinhVatNongTrai.add(sinhVat);
        System.out.println("Da them " + sinhVat.getTenSV() + "vao kho.");
    }

    public void themNguyenLieu (NguyenLieuThuHoach nguyenLieu) {
        this.danhSachNguyenLieuThuHoach.add(nguyenLieu);
        System.out.println("Da them " + nguyenLieu.getTenNL() + "vao kho.");
    }

    public List<SinhVatNongTrai> getDanhSachSinhVatNongTrai () {
        return this.danhSachSinhVatNongTrai;
    }

    public List<NguyenLieuThuHoach> getDanhSachNguyenLieuThuHoach () {
        return this.danhSachNguyenLieuThuHoach;
    }

    public SinhVatNongTrai timSinhVatTheoMa (String maSV) {
        for (SinhVatNongTrai sinhVat : danhSachSinhVatNongTrai) {
            if (sinhVat.getMaSV().equals(maSV)) {
                return sinhVat;
            }
        }
        return null;
    }

    public NguyenLieuThuHoach timNguyenLieuTheoMa (String maNL) {
        for (NguyenLieuThuHoach nguyenLieu : danhSachNguyenLieuThuHoach) {
            if (nguyenLieu.getMaNL().equals(maNL)) {
                return nguyenLieu;
            }
        }
        return null;
    }

    public long tinhTongSoTien () {
        long tongTien = 0;

        for (SinhVatNongTrai sinhVat : danhSachSinhVatNongTrai) {
            tongTien = tongTien + (sinhVat.getGiaban() * sinhVat.getSoLuong());
        }

        for (NguyenLieuThuHoach nguyenLieu : danhSachNguyenLieuThuHoach) {
            tongTien = tongTien + (nguyenLieu.getSoLuong() * nguyenLieu.getSoLuong());
        }

        return tongTien;
    }

    public void xoaTatCa () {
        danhSachSinhVatNongTrai.clear();
        danhSachNguyenLieuThuHoach.clear();
        System.out.println("Da xoa sach kho nguoi mua.");
    }

    public boolean xoaNguyenLieuTheoMa(String maNL) {
        return danhSachNguyenLieuThuHoach.removeIf(nguyenLieu -> nguyenLieu.getMaNL().equals(maNL));
    }

    public boolean xoaSinhVatTheoMa(String maSV) {
        return danhSachSinhVatNongTrai.removeIf(sinhVat -> sinhVat.getMaSV().equals(maSV));
    }



    // Các phương thức getter/setter bị loại do mình sẽ cho Kho là một List, List không thể biết được mình đang muốn get hay set một object cụ thể  nào

    public abstract void hienThiThongTinKho();
}
