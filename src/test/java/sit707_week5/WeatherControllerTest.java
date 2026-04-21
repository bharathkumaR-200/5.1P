package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] localTemperatures;
    private static int nHours;

    @BeforeClass
    public static void setUpBeforeClass() {
        System.out.println("=== setUpBeforeClass ===");

        // Arrange: create controller only once
        wController = WeatherController.getInstance();

        // Arrange: read all temperatures once and store locally
        nHours = wController.getTotalHours();
        localTemperatures = new double[nHours];

        for (int i = 0; i < nHours; i++) {
            localTemperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }

    @AfterClass
    public static void tearDownAfterClass() {
        System.out.println("=== tearDownAfterClass ===");

        if (wController != null) {
            wController.close();
        }
    }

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
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Arrange
        double expectedMin = 1000;
        for (int i = 0; i < nHours; i++) {
            if (expectedMin > localTemperatures[i]) {
                expectedMin = localTemperatures[i];
            }
        }

        // Act
        double actualMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Arrange
        double expectedMax = -1;
        for (int i = 0; i < nHours; i++) {
            if (expectedMax < localTemperatures[i]) {
                expectedMax = localTemperatures[i];
            }
        }

        // Act
        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Arrange
        double sum = 0;
        for (int i = 0; i < nHours; i++) {
            sum += localTemperatures[i];
        }
        double expectedAverage = sum / nHours;

        // Act
        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
    	/*
		 * Remove below comments ONLY for 5.3C task.
		 */
//		System.out.println("+++ testTemperaturePersist +++");
//		
//		// Initialise controller
//		WeatherController wController = WeatherController.getInstance();
//		
//		String persistTime = wController.persistTemperature(10, 19.5);
//		String now = new SimpleDateFormat("H:m:s").format(new Date());
//		System.out.println("Persist time: " + persistTime + ", now: " + now);
//		
//		Assert.assertTrue(persistTime.equals(now));
//		
//		wController.close();


    }
}