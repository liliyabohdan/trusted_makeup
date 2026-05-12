package IA;

public class User extends Person {
    protected String name;
    protected String surname;
    protected String login;
    protected String password;

    public User() {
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

    public User(String name, String surname, String login, String password) {
        super(name, surname, login, password);
    }

}
