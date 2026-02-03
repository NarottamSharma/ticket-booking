package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserBookingService {
    private User user;
    private static final String USERS_PATH = "../localDb/user.json";
    private List<User> userList;
    private  OBJECT_MAPPER = new ObjectMapper();

    public UserBookingService(User user1) throws IOException {
        this.user= user1;
        File users = new File(USERS_PATH);
        userList = ObjectMapper.readValue(users, new TypeReference<List<User>>() {});
    }

    public Boolean loginUser(){
        Optional<user> foundUser = userList.stream().filter(user1 ->{
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user})).findFirst();
            return foundUser.isPresent();
    }


}
