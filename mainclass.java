import java.util.*;
public class mainclass 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        Library service=new Library();
        int choice;
        do
        {
            System.out.println("\n ================ LIBRARY SYSTEM ================");
            System.out.println("1. Add User ");
            System.out.println("2. Add book");
            System.out.println("3. View Book ");
            System.out.println("4. View User");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book ");
            System.out.println("7. Delete Book");
            System.out.println("8. Delete User");
            System.out.println("9. Exit ");
            try
            {
                System.out.println("Enter your choice");
                choice =Integer.parseInt(sc.nextLine());
                
                switch(choice)
                {
                    case 1->
                    {
                        System.out.println("Enter User Name");
                        String name=sc.nextLine();
                        service.addUser(name);
                    }
                    case 2->
                    {
                        System.out.println("Enter Book Name");
                        String name=sc.nextLine();
                        service.addBook(name);
                    }
                    case 3 ->
                    {
                        List<Book> books=service.getAllBooks();
                        for(Book b:books)
                        {
                            System.out.println(b);
                        }
                    }
                    case 4->
                    {
                        service.viewUserwithBooks();
                    }
                    case 5->
                    {
                        System.out.println(" Enter Book Id :");
                        int bid=Integer.parseInt(sc.nextLine());
                        System.out.println("Enter User id");
                        int uid=Integer.parseInt(sc.nextLine());
                        service.issueBook(bid,uid);

                    }
                    case 6 ->
                    {
                        System.out.println("Enter User id : ");
                        int id=Integer.parseInt(sc.nextLine());
                        service.returnBook(id);
                    }
                    case 7->
                    {
                        System.out.println("Enter Id");
                        int id=Integer.parseInt(sc.nextLine());
                        service.deleteBook(id);
                    }
                    case 8->
                    {
                        System.out.println(" Enter User id");
                        int id=Integer.parseInt(sc.nextLine());
                        service.deleteUser(id);
                    }
                    case 9->
                    {
                        System.out.println("Exiting.............");
                    }
                    default ->
                    {
                        System.out.println("Invalid Option");
                    }
                    
                }
                
            }
            catch(Exception y)
                {
                    System.out.println(" Enter Valid Input");
                    choice=0;
                   continue;
                }
        }while(choice!=9);
        sc.close();
    }
}
