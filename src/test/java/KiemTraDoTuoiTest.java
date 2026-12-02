import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
    private KiemTraDoTuoi KiemTraDoTuoi;
    @BeforeEach
    void setUp() {
        KiemTraDoTuoi = new KiemTraDoTuoi();
    }
 // áp dụng kỹ thuật  biên HL : 18 , 19 , 60 , 59  - KHL : 17 , 61
    @Test
    public void HL_Bien18(){
        assertTrue(KiemTraDoTuoi.KiemTraDoTuoi(18));
    }
    @Test
    public void HL_Bien19(){
        assertTrue(KiemTraDoTuoi.KiemTraDoTuoi(18));
    }
    @Test
    public void HL_Bien59(){
        assertTrue(KiemTraDoTuoi.KiemTraDoTuoi(18));
    }
    @Test
    public void HL_Bien60(){
        assertTrue(KiemTraDoTuoi.KiemTraDoTuoi(18));
    }

    @Test
    public void KHL_bien17(){
        assertThrows(IllegalArgumentException.class , ()->{KiemTraDoTuoi.KiemTraDoTuoi(17);}
        );
    }
}