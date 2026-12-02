public class SinhVien {
    private String ma;
    private String ten;
    private int tuoi;
    private float hocKy;
    private float diemTB;
    private String chuyenNganh;
    public SinhVien(){}


    public SinhVien(String ma, String ten, int tuoi, float hocKy, float diemTB, String chuyenNganh) {
        this.ma = ma;
        this.ten = ten;
        this.tuoi = tuoi;
        this.hocKy = hocKy;
        this.diemTB = diemTB;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getHocKy() {
        return hocKy;
    }

    public void setHocKy(float hocKy) {
        this.hocKy = hocKy;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }
}
