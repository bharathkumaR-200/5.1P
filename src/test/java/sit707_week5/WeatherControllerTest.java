package sit707_week5;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.junit.Assert;
import org.junit.Test;

public class WeatherControllerTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "224667084";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Bharath Kumar CP";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");

        // Arrange
        WeatherController wController = WeatherController.getInstance();

        Calendar calendar = Calendar.getInstance();
        calendar.set(2026, Calendar.JANUARY, 1, 10, 15, 30);
        Date fixedDate = calendar.getTime();

        WeatherController.setFixedDateForTesting(fixedDate);

        SimpleDateFormat sdf = new SimpleDateFormat("H:m:s");
        String expectedTime = sdf.format(fixedDate);

        // Act
        String persistTime = wController.persistTemperature(10, 19.5);

        // Assert
        Assert.assertEquals(expectedTime, persistTime);

        // Cleanup
        WeatherController.clearFixedDateForTesting();
        wController.close();
    }
}