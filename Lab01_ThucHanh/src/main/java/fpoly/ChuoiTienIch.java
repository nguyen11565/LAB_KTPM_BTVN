package fpoly;

public class ChuoiTienIch {

    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String lower = s.toLowerCase();
        return lower.equals(daoNguoc(lower));
    }

    public int demNguyenAm(String s) {
        int dem = 0;
        String lower = s.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if ("aeiouy".indexOf(lower.charAt(i)) != -1) {
                dem++;
            }
        }
        return dem;
    }
}