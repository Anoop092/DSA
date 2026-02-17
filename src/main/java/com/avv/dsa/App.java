package com.avv.dsa;

import com.avv.dsa.linked_list.LinkedList;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        LinkedList ll = new LinkedList();
        for(int i = 1; i <=10; i++) {
        	ll.append(i*i);
        }
        System.out.println(ll);
        ll.pop(1);
        System.out.println(ll);
        
    }
}
