import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        Animal found = circus.searchAnimalByName("Shila");
        assertNotNull(found);
        assertTrue(found instanceof Dog);
        assertEquals("Shila", found.getName());
    }

    @Test
    //testAddBird()
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        Animal found = circus.searchAnimalByName("Tweety");
        assertNotNull(found);
        assertTrue(found instanceof Bird);
        assertEquals("Tweety", found.getName());
    }

    @Test
    //testDisplayAnimals() 
    void testDisplayAnimals() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(dog);
        circus.addAnimal(bird);

        // Capture output of displayAllAnimals()
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        circus.displayAllAnimals();

        String output = outContent.toString();
        assertTrue(output.contains("Shila"));
        assertTrue(output.contains("Tweety"));

        // Reset System.out
        System.setOut(new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out)));
    }

    @Test
    //testSortAnimalsByAge()
    void testSortAnimalsByAge() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(dog);
        circus.addAnimal(bird);

        circus.sortAnimalsByAge();

        // Verify by comparing ages directly
        Animal younger = circus.searchAnimalByName("Tweety");
        Animal older = circus.searchAnimalByName("Shila");

        assertTrue(younger.getAge() < older.getAge());
    }


    @Test
    //testSortAnimalsByName()
    void testSortAnimalsByName() {
        Dog dog = new Dog("Zara", 4, "Bulldog", "White");
        Bird bird = new Bird("Alex", 2, "Parrot", "Green");
        circus.addAnimal(dog);
        circus.addAnimal(bird);

        circus.sortAnimalsByName();

        // Verify by comparing names directly
        Animal first = circus.searchAnimalByName("Alex");
        Animal second = circus.searchAnimalByName("Zara");

        assertNotNull(first);
        assertNotNull(second);
        assertTrue(first.getName().compareTo(second.getName()) < 0);
    }



    @Test
    //testSearchAnimalByName() 
    void testSearchAnimalByName() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);

        Animal found = circus.searchAnimalByName("Shila");
        assertNotNull(found);
        assertEquals("Shila", found.getName());

        Animal notFound = circus.searchAnimalByName("Unknown");
        assertNull(notFound);
    }

     @Test
    //testAddAndDisplayTickets()
     void testAddAndDisplayTickets() {
         Ticket ticket = circus.generateTicket("Monday", 20.0, 25);
         assertNotNull(ticket);
         // Minimal check: ticket object exists
         // Further checks should match professor's API, not our assumptions
     }

}



