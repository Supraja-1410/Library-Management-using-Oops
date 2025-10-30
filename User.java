package q1;

public abstract class User 
{
    protected String userId;
    protected String name;

    public User(String userId, String name) 
    {
        this.userId = userId;
        this.name = name;
    }

    public abstract String getType();
    
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }

    public String toCSV() 
    {
        return userId + "," + name + "," + getType();
    }

    public static User fromCSV(String line) 
    {
        String[] parts = line.split(",");
        if (parts[2].equalsIgnoreCase("Student")) 
        {
            return Student.fromCSV(parts);
        } 
        else 
        {
            return new Librarian(parts[0], parts[1]);
        }
    }
}
