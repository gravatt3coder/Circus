import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
        System.out.println(name + " gallops across the arena.");
    }

    @Override
	//makeSound()
    public void makeSound() {
        System.out.println("Neigh!");
    }

    @Override
	//getName()
    public String getName() {
        return name;
    }

    @Override
	//getAge()
    public int getAge() {
        return age;
    }
  
    @Override
	//equals()
		// Check for reference equality
		// Check for null or different class
		// Compare fields for logical equality	 
    public boolean equals(Object o) {
        // Check for reference equality
        if (this == o) return true;
        // Check for null or different class
        if (o == null || getClass() != o.getClass()) return false;
        // Compare fields for logical equality
        Horse horse = (Horse) o;
        return age == horse.age &&
                Objects.equals(name, horse.name) &&
                Objects.equals(species, horse.species) &&
                Objects.equals(color, horse.color);
    }

    @Override
	//toString()
    public String toString() {
        return "Horse{name='" + name + "', age=" + age +
                ", species='" + species + "', color='" + color + "'}";
    }
 
}
