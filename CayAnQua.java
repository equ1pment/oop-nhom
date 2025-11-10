public class CayAnQua extends CayTrong {
    public CayAnQua (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }
    
    @Override
    public String getPhanLoaiCay() {
        return "Cay an qua";
    }
}
