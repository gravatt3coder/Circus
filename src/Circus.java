import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    private List<Ticket> tickets;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    // Add building
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    // Display building
    public void displayAllBuildings() {
        for (Building b : buildings) {
            System.out.println(b.toString());
        }
    }
    // Add person
        public void addPerson(Person person) {
            persons.add(person);
        }

    // Display person
        public void displayAllPersons() {
            for (Person p : persons) {
                System.out.println(p.toString());
            }
        }

    // Add animal
        public void addAnimal(Animal animal) {
            animals.add(animal);
        }

    // Display animal using toString() method
        public void displayAllAnimals() {
            for (Animal a : animals) {
                System.out.println(a.toString());
            }
        }

    // Selection sort to sort animals by age
        public void sortAnimalsByAge() {
            // Outer loop: go through each position in the list
            for (int i = 0; i < animals.size() - 1; i++) {
                // Assume the current position i has the smallest age
                int minIndex = i;

                // Inner loop: look at the rest of the list
                for (int j = i + 1; j < animals.size(); j++) {
                    // If we find an animal younger than our current minimum
                    if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                        // Update minIndex to this new position
                        minIndex = j;
                    }
                }

                // Swap the animal at i with the animal at minIndex
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }
    
    // Selection sort to sort animals by name
        public void sortAnimalsByName() {
            // Outer loop: go through each position in the list
            for (int i = 0; i < animals.size() - 1; i++) {
                // Assume the current position i has the "smallest" name
                int minIndex = i;

                // Inner loop: look at the rest of the list
                for (int j = i + 1; j < animals.size(); j++) {
                    // Compare names alphabetically using compareTo
                    if (animals.get(j).getName().compareTo(animals.get(minIndex).getName()) < 0) {
                        // Update minIndex if we find a name that comes earlier
                        minIndex = j;
                    }
                }

                // Swap the animal at i with the animal at minIndex
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }


        // Search for an animal by name
        public Animal searchAnimalByName(String name) {
            for (Animal a : animals) {
                if (a.getName().equalsIgnoreCase(name)) {
                    return a;
                }
            }
            return null; // not found
        }
    
    // Add ticket
        public void addTicket(Ticket ticket) {
            tickets.add(ticket);
        }

    // Generate ticket
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);  // Pass dayOfWeek, basePrice, age to Ticket constructor
        addTicket(ticket);
        return ticket;
    }
}
