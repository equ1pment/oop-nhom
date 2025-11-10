public class CayLuongThuc extends CayTrong {
    public CayLuongThuc (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    @Override
    public String getPhanLoaiCay() {
        return "Cay luong thuc";
    }
}