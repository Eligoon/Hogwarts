package hogwarts.data;

public class Teacher
{
    // Fields
    private String name;
    private House house;

    // Constructor
    public Teacher(String name, House house)
    {
        this.name = name;
        this.house = house;
    }

    public String getName()
    {
        return name;
    }

    public House getHouse()
    {
        return house;
    }
}
