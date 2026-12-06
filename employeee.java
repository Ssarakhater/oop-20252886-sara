/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication48;

/**
 *
 * @author sara khater
 */
public class employeee {
    private int  employeeId;
    private String name;
    private double basicSalary;

    public employeee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }
    public double calculateSalary(double bonus){
    return basicSalary+bonus;
    }
   
    public double calculateSalary(){
    return basicSalary;
    }
    public void  displayInfo(){
        System.out.println("employee name "+name);
        System.out.println("employee ID "+employeeId);
        System.out.println("employee basic salary "+basicSalary);
    }

    @Override
    public String toString() {
        return "employeee{" + "employeeId=" + employeeId + ", name=" + name + ", basicSalary=" + basicSalary + '}';
    }
    
            
    
}
