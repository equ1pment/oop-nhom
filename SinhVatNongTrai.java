public abstract class SinhVatNongTrai {
    private String maSV;
    private String tenSV;
    private int soLuong;
    private long giaban;

    public SinhVatNongTrai (String maSV, String tenSV, int soLuong, long giaban) {
        this.maSV = maSV;
        this.tenSV = tenSV;
        this.soLuong = soLuong;
        this.giaban = giaban;
    }

    public String getMaSV() {
        return this.maSV;
    }

    public String getTenSV() {
        return this.tenSV;
    }

    public int getSoLuong() {
        return this. soLuong;
    }

    public long getGiaban() {
        return giaban;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
    public void setGiaban(long giaban) {
        this.giaban = giaban;
    }

    public String toString () {
        return "Ma so sinh vat: " + this.maSV + " | Loai sinh vat: " + getLoaiSinhVat() + " | Ten sinh vat: " + this.tenSV + " | So luong: " + this.soLuong;
    }

    public abstract String getLoaiSinhVat ();
}