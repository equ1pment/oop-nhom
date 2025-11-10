public abstract class DongVat extends SinhVatNongTrai {

    public DongVat (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    public abstract String getPhanLoaiDongVat ();

    @Override
    public String getLoaiSinhVat() {
        return "Dong vat";
    }
}