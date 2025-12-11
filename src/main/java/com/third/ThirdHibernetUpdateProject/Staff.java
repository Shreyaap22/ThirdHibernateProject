package com.third.ThirdHibernetUpdateProject;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ADD THIS
    @Column(name = "staff_id")
    private int staffId;

    @Column(name = "staff_name")
    private String staffName;

    @Column(name = "role")
    private String role;

    @Column(name = "salary")
    private double salary;

    public Staff() {}

    public Staff(String staffName, String role, double salary) {
        this.staffName = staffName;
        this.role = role;
        this.salary = salary;
    }

    public Staff(int staffId, String staffName, String role, double salary) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.role = role;
        this.salary = salary;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public String getRole() {
        return role;
    }

    public double getSalary() {
        return salary;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Staff [staffId=" + staffId + ", staffName=" + staffName + ", role=" + role + ", salary=" + salary + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(role, salary, staffId, staffName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Staff other = (Staff) obj;
        return Objects.equals(role, other.role)
                && Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary)
                && staffId == other.staffId
                && Objects.equals(staffName, other.staffName);
    }
}
