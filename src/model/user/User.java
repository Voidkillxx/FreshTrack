package model.user;

public class User {
    private static int count = 0;
    private final String  userId;
    private final String name;
    private final String password;
    private final String username;

    public User(String name, String password, String username) {
        this.userId = formatUserId();
        this.name = name;
        this.password = password;
        this.username = username;
    }

    public String formatUserId(){
        return String.format("USER-%03d",++count);
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public String getUserId() {
        return userId;
    }
    public void setCount (int newCount){
        count = newCount;
    }


}
