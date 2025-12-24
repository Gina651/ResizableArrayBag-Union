/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

//package com.mycompany.test;
//import com.mycompany.bag.BagInterface;
//import com.mycompany.bag.ResizableArrayBag;

/**
 *
 * @author Gina
 */
public class Test {
    public static void main(String[] args) {
        BagInterface<String> bag1 = new ResizableArrayBag<>();
        BagInterface<String> bag2 = new ResizableArrayBag<>();

        // Add items to bag1
        bag1.add("a");
        bag1.add("b");
        bag1.add("c");

        // Add items to bag2
        bag2.add("b");
        bag2.add("b");
        bag2.add("d");
        bag2.add("e");

        // Perform union
        BagInterface<String> unionBag = bag1.union(bag2);

        // Print contents of unionBag
        System.out.println("Contents of union bag:");
        Object[] unionArray = unionBag.toArray();
        for (Object item : unionArray) {
            System.out.print((String) item + " ");
        }
        System.out.println();

        System.out.println("Contents of bag1:");
        Object[] bag1Array = bag1.toArray();
        for (Object item : bag1Array) {
            System.out.print((String) item + " ");
        }
        System.out.println();

        System.out.println("Contents of bag2:");
        Object[] bag2Array = bag2.toArray();
        for (Object item : bag2Array) {
            System.out.print((String) item + " ");
        }
        System.out.println();


    }
}
