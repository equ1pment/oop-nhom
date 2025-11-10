public abstract class CayTrong extends SinhVatNongTrai {
    public CayTrong (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    public abstract String getPhanLoaiCay ();

    @Override
    public String getLoaiSinhVat() {
        return "Cay trong";
    }
}