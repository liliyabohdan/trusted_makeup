package IA;

public abstract class Person {
    private String name;
    private String surname;
    private String login;
    private String password;
    public Person(String name, String surname, String login, String password) {
        this.name = name;
        this.surname = surname;
        this.login = login;
        this.password = password;
    }
    public Person() {
        this.name=name;
        this.surname = surname;
        this.login = login;
        this.password = password;
    }
    abstract public String getLogin();
    abstract public String getPassword();
    abstract public void setLogin(String login);
    abstract public void setPassword(String password);
}


