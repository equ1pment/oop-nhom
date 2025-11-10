public class NguyenLieuTuDongVat extends NguyenLieuThuHoach {
    public NguyenLieuTuDongVat (String maNL, String tenNL, int soLuong, long giaban) {
        super(maNL, tenNL, soLuong, giaban);
    }

    public String getLoaiNguyenLieu () {
        return "Nguyen lieu tu dong vat";
    }
}
