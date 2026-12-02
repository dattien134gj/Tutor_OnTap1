import java.util.ArrayList;
import java.util.List;

public class SinhVienServices {
    private List<SinhVien>  dsSinhVien = new ArrayList<>();
        //them
    public void them(SinhVien sv){
        dsSinhVien.add(sv);
    }
    //sua
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi!=null){
            throw new IllegalArgumentException("Doi tuong sinh vien ko duoc de trong");
        }
        //validate trong
        if (svMoi.getMa() == null || svMoi.getMa().trim().isEmpty()||
                svMoi.getTen()==null || svMoi.getTen().trim().isEmpty() ||
                svMoi.getChuyenNganh()==null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Sinh vien ko duoc de trong");

        }
        //validate diem
        if (svMoi.getDiemTB() <0.0f || svMoi.getDiemTB() > 10.0f){
            throw new IllegalArgumentException("diem phai tu 1 - 10");
        }
        for (SinhVien sv : dsSinhVien) {
            if(sv.getMa().equals(svMoi.getMa())){
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTB(svMoi.getDiemTB());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                sv.setHocKy(svMoi.getHocKy());
            return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay ma sinh vien");
    }
}
