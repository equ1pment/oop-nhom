public class CayCongNghiep extends CayTrong {
    public CayCongNghiep (String maSV, String tenSV, int soLuong, long giaban) {
        super(maSV, tenSV, soLuong, giaban);
    }

    @Override
    public String getPhanLoaiCay() {
        return "Cay cong nghiep";
    }
}