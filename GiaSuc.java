public class GiaSuc extends DongVat {
    public GiaSuc (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    @Override
    public String getPhanLoaiDongVat() {
        return "Gia suc";
    }
}
