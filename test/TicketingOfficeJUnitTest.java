import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
	//setUp()
    void setUp() {
        office = new TicketingOffice("White", 80.0, 40.0);
    }

    @Test
	//testConstructor()
    void testConstructor() {
        assertEquals("White", office.getColor(), "Initial color is incorrect.");
        assertEquals(80.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(40.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
    void testSetSize() {
        office.setSize(100.0, 50.0);
        assertEquals(100.0, office.getLength(), 0.001, "Length after setSize is incorrect.");
        assertEquals(50.0, office.getWidth(), 0.001, "Width after setSize is incorrect.");
    }

	@Test
	//testSetColor()
    void testSetColor() {
        office.setColor("Blue");
        assertEquals("Blue", office.getColor(), "Color after setColor is incorrect.");
    }

    @Test
	//testSetBuildingType()
    void testSetBuildingType() {
        office.setBuildingType("Booth");
        assertEquals("Booth", office.getBuildingType(), "Building type after setBuildingType is incorrect.");
    }
      
    @Test
	//testToString()	
    void testToString() {
        String output = office.toString();
        assertTrue(output.contains("White"), "toString should contain color.");
        assertTrue(output.contains("80.00"), "toString should contain length formatted to two decimals.");
        assertTrue(output.contains("40.00"), "toString should contain width formatted to two decimals.");
        assertTrue(output.contains("Ticketing Office"), "toString should contain building type.");
    }

    
}
