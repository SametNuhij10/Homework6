package Homework1;

public class User {
    private String name;
    private String role;

    public User(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String printGreetingFromTemplate(char[] template) {
        for (char ch : template) {
            if (ch == '*') {
                if (role != null && !role.isEmpty()) {
                    System.out.print(role.charAt(0));
                }
            } else if (ch == '#') {
                if (name != null && !name.isEmpty()) {
                    System.out.print(name.charAt(0));
                }
            } else if (ch == '^') {
                if (name != null ) {
                    System.out.print(name);
                }
            } else if (ch == '%') {
                if (role != null&& !role.isEmpty()) {
                    System.out.print(role);
                }
            } else {
                System.out.print(ch);
            }
        }
        System.out.println();
        return null;
    }

    @Override
    public String toString() {
        return String.format("User{Name='%s', Role='%s'}", name, role);
    }
}
