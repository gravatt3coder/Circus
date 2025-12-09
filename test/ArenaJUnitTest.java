import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
    void testSetSize() {
        arena.setSize(120.0, 60.0);
        assertEquals(120.0, arena.getLength(), 0.001, "Length after setSize is incorrect.");
        assertEquals(60.0, arena.getWidth(), 0.001, "Width after setSize is incorrect.");
    }

    @Test
	//testSetColor()
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor(), "Color after setColor is incorrect.");
    }

    @Test
	//testSetBuildingType()
    void testSetBuildingType() {
        arena.setBuildingType("Stadium");
        assertEquals("Stadium", arena.getBuildingType(), "Building type after setBuildingType is incorrect.");
    }

    @Test
	//testToString()
    void testToString() {
        String output = arena.toString();
        assertTrue(output.contains("Blue"), "toString should contain color.");
        assertTrue(output.contains("100.00"), "toString should contain length formatted to two decimals.");
        assertTrue(output.contains("50.00"), "toString should contain width formatted to two decimals.");
        assertTrue(output.contains("Arena"), "toString should contain building type.");
    }

}
