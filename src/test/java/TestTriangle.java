import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.Triangle;

public class TestTriangle {
    
    @Test
    public void testCalcArea_30_35_525() {
        double actual = Triangle.calcArea(30, 35);
        double expected = 525.0;
        Assert.assertEquals(actual, expected);
    }
    @Test
    public void testCalcArea_130_135_8775() {
        double actual = Triangle.calcArea(130, 135);
        double expected = 8775.0;
        Assert.assertEquals(actual, expected);
    }
}
