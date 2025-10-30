package q1;

public class Librarian extends User{
    public Librarian(String userId, String name) 
    {
        super(userId, name);
    }

    public String getType() 
    {
        return "Librarian";
    }
}