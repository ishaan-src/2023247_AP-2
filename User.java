public class User implements CourseSystem{

     String username;
     String password;
     String contact;
     String name;

    public User(){
        
    }
    public User(String username, String contact, String password, String name) {
        this.username = username;
        this.contact = contact;
        this.password = password;
        this.name = name;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getContact() {
        return this.contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public void printMyDetails(){
        System.out.println(name);
        System.out.println(contact);
        System.out.println(username);
    }

}


