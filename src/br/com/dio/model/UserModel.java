package br.com.dio.model;

import java.time.LocalDate;
import java.util.Objects;

public class UserModel {
    private Long id;

    private String name;

    private String email;

    private LocalDate bithday;

    public UserModel() {
    }

    public UserModel(Long id, String name, String email, LocalDate bithday) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.bithday = bithday;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBithday() {
        return bithday;
    }

    public void setBithday(LocalDate bithday) {
        this.bithday = bithday;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof UserModel userModel)) return false;
        return id == userModel.id &&
                Objects.equals(name, userModel.name) &&
                Objects.equals(email, userModel.email) &&
                Objects.equals(bithday, userModel.bithday);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, bithday);
    }

    @Override
    public String toString() {
        return "UserModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", bithday=" + bithday +
                '}';
    }
}
