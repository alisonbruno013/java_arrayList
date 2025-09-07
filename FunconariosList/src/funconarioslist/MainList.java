/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funconarioslist;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 *
 * @author alison
 */
public class MainList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Integer> ids = new ArrayList<>();
        List<String> names = new ArrayList<>();
        List<Double> salary = new ArrayList<>();

        System.out.println("How many employees will be registered? ");
        int quatityEmployees = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < quatityEmployees; i++) {
            System.out.println("Emplyoee #" + (i + 1));
            System.out.print("Id: ");
            ids.add(sc.nextInt());
            sc.nextLine();
            System.out.print("Name: ");
            names.add(sc.nextLine());
            System.out.print("Salary: ");
            salary.add(sc.nextDouble());

        }

        System.out.print("Enter the employee id that will have salary increase: ");
        int id_increase = sc.nextInt();
        
        if (ids.stream().filter(x -> x == id_increase).findFirst().orElse(null) == null) {
            System.out.println("This id does not exist!");
        } else {

            System.out.print("Enter the percentage: ");
            double percen = sc.nextDouble();

            int posi = ids.indexOf(id_increase);

            double new_Salary = salary.get(posi) * percen;
            salary.remove(posi);
            salary.add(posi, new_Salary);

        }

        System.out.println("List of employees: ");
        for (int i = 0; i < ids.size(); i++) {
            System.out.println(ids.get(i) + ", " + names.get(i) + ", " + salary.get(i));
        }

        sc.close();
    }

}
