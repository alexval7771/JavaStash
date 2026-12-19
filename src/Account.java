public class Account {
    private int id;
    private String name;
    private String lastName;
    private int balance;
    private String login;
    private String password;

    Account(int id, String name, String lastName, int balance, String login, String password) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.balance = balance;
        this.login = login;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getLastName() {
        return lastName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", balance=" + balance +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
