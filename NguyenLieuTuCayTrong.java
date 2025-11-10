public class NguyenLieuTuCayTrong extends NguyenLieuThuHoach {
    public NguyenLieuTuCayTrong (String maNL, String tenNL, int soLuong, long giaban) {
        super(maNL, tenNL, soLuong, giaban);
    }

    public String getLoaiNguyenLieu () {
        return "Nguyen lieu tu cay trong";
    }
}