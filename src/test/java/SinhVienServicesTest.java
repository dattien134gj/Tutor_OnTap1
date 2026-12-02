import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServicesTest {
    private SinhVienServices services;
    @BeforeEach
    void setUp() {
        services = new SinhVienServices();
        services.them(new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,9.0f,"IT") );
    }
    @Test
    public void HL_suaSV_tuongduong(){
       SinhVien svMoi =  new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,9.0f,"IT");
    }
    //Bang diem HL : 1 , 9 ,10
    @Test
    public void HL_suaSV_bien0(){
        SinhVien svMoi =  new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,9.0f,"IT");
    }@Test
    public void HL_suaSV_bien1(){
        SinhVien svMoi =  new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,1.0f,"IT");
    }@Test
    public void HL_suaSV_bien9(){
        SinhVien svMoi =  new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,9.0f,"IT");
    }
    @Test
    public void HL_suaSV_bien10(){
        SinhVien svMoi =  new SinhVien("SV001 " , "Doan Tien Dat" , 17 ,3 ,10.0f,"IT");
    }
    //validate cac truong k de trong
    @Test
    public void KHL_maTrong(){
        SinhVien svMoi =  new SinhVien(" " , "Doan Tien Dat" , 0 ,0 ,10.0f,"IT");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSinhVien(svMoi);});
    }
    @Test
    public void KHL_tenTrong(){
        SinhVien svMoi =  new SinhVien("SV001 " , "" , 0 ,0 ,10.0f,"IT");
        assertThrows(IllegalArgumentException.class, () -> {services.suaSinhVien(svMoi);});
    }
    @Test
    public void KHL_chuyenNganhTrong(){
        SinhVien svMoi =  new SinhVien(" SV001" , "Doan Tien Dat" , 0 ,0 ,10.0f,"");
        assertThrows(IllegalArgumentException.class, () -> {services.suaSinhVien(svMoi);});
    }
}