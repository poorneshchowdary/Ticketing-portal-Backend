package klu.model;

public class LoginResponse {

    private String jwt;
    private String role;
    private String email;
    private String name;

    public LoginResponse(
            String jwt,
            String role,
            String email,
            String name) {

        this.jwt = jwt;
        this.role = role;
        this.email = email;
        this.name = name;
    }

    public String getJwt() {
        return jwt;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
}