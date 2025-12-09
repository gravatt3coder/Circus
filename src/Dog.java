import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
        System.out.println(name + " runs around energetically.");
    }

    @Override
	//makeSound()
    public void makeSound() {
        System.out.println("Woof!");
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
	//clone()
    public Dog clone() {
        return new Dog(this.name, this.age, this.species, this.color);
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
        Dog dog = (Dog) o;
        return age == dog.age &&
                Objects.equals(name, dog.name) &&
                Objects.equals(species, dog.species) &&
                Objects.equals(color, dog.color);
    }

    @Override
	//toString() 
    public String toString() {
        return "Dog{name='" + name + "', age=" + age +
                ", species='" + species + "', color='" + color + "'}";
    }
}    
