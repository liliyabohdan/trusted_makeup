package IA;

public class Admin extends Person{
    protected String name;
    protected String surname;
    protected String login;
    protected String password;
    public Admin(String name, String surname, String login, String password){
        super(name, surname, login, password);
    }
    public Admin(){
        super();
    }
    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
