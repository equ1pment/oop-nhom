public class GiaCam extends DongVat {
    public GiaCam (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    @Override
    public String getPhanLoaiDongVat() {
        return "Gia cam";
    }
}
