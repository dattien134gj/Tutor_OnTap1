public class KiemTraDoTuoi {
    public boolean KiemTraDoTuoi(int tuoi) {
        if(tuoi < 18 || tuoi > 60){
            throw new IllegalArgumentException("do tuoi tu 18 - 60");
        }
        return true;
    }
}
