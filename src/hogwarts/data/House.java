package hogwarts.data;

public class House
{
    // Field
    private String name;

    // Constructor
    public House(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString()
    {
        return name;
    }
}
