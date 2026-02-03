package ticket.booking.entities;

import java.util.List;

public class User {
    private  String name;
    private  String password;
    private  String hashedPassword;
    private List<Ticket> tickedBook;
    private String userId;

    public String getName(){
        return this.name;
    }
}
