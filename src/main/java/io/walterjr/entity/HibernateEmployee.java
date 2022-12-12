package io.walterjr.entity;

import io.walterjr.mapper.EmployeeMapper;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "`EMPLOYEE`")
public class HibernateEmployee implements Serializable {
    @Id
    @Column(name = EmployeeMapper.COL_ID)
    private Integer id;

    @Column(name = EmployeeMapper.COL_LAST_NAME)
    private String lastName;

    @Column(name = EmployeeMapper.COL_FIRST_NAME)
    private String firstName;

    @Column(name = EmployeeMapper.COL_EMAIL)
    private String email;

    @Column(name = EmployeeMapper.COL_UUID)
    private UUID uuid;

    @Column(name = EmployeeMapper.COL_BIRTHDATE)
    private LocalDate birthDate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", uuid=" + uuid +
                ", birthDate=" + birthDate +
                '}';
    }
}
