import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
        System.out.println(name + " flies gracefully through the arena.");
    }

    @Override
	//makeSound()
    public void makeSound() {
        System.out.println("Tweet!");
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
        if (this == o) return true;              // same object
        if (o == null || getClass() != o.getClass()) return false; // null or different class
        Bird bird = (Bird) o;
        return age == bird.age &&
                Objects.equals(name, bird.name) &&
                Objects.equals(species, bird.species) &&
                Objects.equals(color, bird.color); // compare key fields
    }

    @Override
	//toString()
    public String toString() {
        return "Bird{name='" + name +
                "', age=" + age +
                ", species='" + species +
                "', color='" + color + "'}";
    }
  
}
