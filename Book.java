public class Book
{
    private int id;
    private String name;
    private boolean is_issued;
    private String userName;

public Book(int id, String name, boolean isi_ssued, String userName)
{
    this.id=id;
    this.name=name;
    this.is_issued=is_issued;
    this.userName=userName;
}
@Override
public String toString()
{
    return id + " | " + name + " | " + is_issued + " | " + userName;
}
}