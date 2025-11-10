public abstract class NguyenLieuThuHoach {
    private String maNL;
    private String tenNL;
    private int soLuong;
    private long giaban;

    public NguyenLieuThuHoach (String maNL, String tenNL, int soLuong, long giaban) {
        this.maNL = maNL;
        this.tenNL = tenNL;
        this.soLuong = soLuong;
        this.giaban = giaban;
    }

    public String getMaNL() {
        return maNL;
    }

    public String getTenNL() {
        return tenNL;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public long getGiaban() {
        return giaban;
    }

    public void setMaNL(String maNL) {
        this.maNL = maNL;
    }
    
    public void setTenNL(String tenNL) {
        this.tenNL = tenNL;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setGiaban(long giaban) {
        this.giaban = giaban;
    }

    public String toString() {
        return "Ma nguyen lieu: " + this.maNL +  " | Loai nguyen lieu: " + getLoaiNguyenLieu() + " | Ten nguyen lieu: " + this.tenNL + " | So luong: " + this.soLuong + " | Gia ban: " + this.giaban;
    }

    public abstract String getLoaiNguyenLieu ();
}