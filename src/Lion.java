import java.util.Objects;

public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
        System.out.println(name + " prowls through the arena.");
    }
	
    @Override
	//makeSound()
    public void makeSound() {
        System.out.println("Roar!");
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
        Lion lion = (Lion) o;
        return age == lion.age &&
                Objects.equals(name, lion.name) &&
                Objects.equals(species, lion.species) &&
                Objects.equals(color, lion.color);
    }
    
    @Override
	//toString()
    public String toString() {
        return "Lion{name='" + name + "', age=" + age +
                ", species='" + species + "', color='" + color + "'}";
    }

}
