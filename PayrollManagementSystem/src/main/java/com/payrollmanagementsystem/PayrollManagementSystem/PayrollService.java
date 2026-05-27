package com.payrollmanagementsystem.PayrollManagementSystem;

public class PayrollService {

    public static double calculateNetSalary(
            double basic,
            double bonus,
            double tax)

            throws InvalidSalaryException,
            InvalidTaxException{


        if(basic<1000){

            throw new InvalidSalaryException(
                    "Salary cannot be less than 1000");
        }

        if(tax<0){

            throw new InvalidTaxException(
                    "Tax cannot be negative");
        }

        return basic+bonus-tax;

    }

}