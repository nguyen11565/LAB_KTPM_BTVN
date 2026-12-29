package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChuoiTienIchTest {

    private final ChuoiTienIch cti = new ChuoiTienIch();

    @Test
    public void testDaoNguoc() {
        assertEquals("cba", cti.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "\"{0}\" la chuoi doi xung")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    public void testLaDoiXung(String s) {
        assertTrue(cti.laDoiXung(s));
    }

    @ParameterizedTest(name = "\"{0}\" co {1} nguyen am")
    @CsvSource({
        "java, 2",
        "fpoly, 2",
        "xyz, 1",
        "bcd, 0"
    })
    public void testDemNguyenAm(String s, int mongDoi) {
        assertEquals(mongDoi, cti.demNguyenAm(s));
    }
}