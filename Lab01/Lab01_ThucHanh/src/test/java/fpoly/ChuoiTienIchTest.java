package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChuoiTienIchTest {

    private final ChuoiTienIch cti = new ChuoiTienIch();

    @Test
    public void testDaoNguoc() {
        assertEquals("cba", cti.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "laDoiXung({0}) = true")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    public void testLaDoiXung(String s) {
        assertTrue(cti.laDoiXung(s));
    }

    @ParameterizedTest(name = "demNguyenAm({0}) = {1}")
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