package com.framework.demo;
import java.util.Scanner;

import com.framework.demo.dao.EmployeeDao;
//import com.framework.demo.dto.Product;
public class App 
{
    public static void main( String[] args )
    {
//    	Scanner scn = new Scanner(System.in);
    	EmployeeDao.findEmployee(1);
    }
}
