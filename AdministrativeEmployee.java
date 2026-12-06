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
public class AdministrativeEmployee extends employeee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee( int employeeId, String name, double basicSalary,String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }
    @Override
    public double calculateSalary(){
    return getBasicSalary()+(workingHours*50);
    }
    @Override
    public void displayInfo(){
    super.displayInfo();
        System.out.println("department "+department);
        System.out.println("workingHours "+workingHours);
    }

    @Override
    public String toString() {
        return super.toString()+"department=" + department + ", workingHours=" + workingHours ;
    }
    
}
