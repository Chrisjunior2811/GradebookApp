/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package gradebookapp;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author volle
 */
public class GradebookTest {
    
    public GradebookTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {      
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of addStudent method, of class Gradebook.
     */
    @Test
    public void testAddStudent() {
        System.out.println("addStudent");
        Student s = null;
        Gradebook instance = new Gradebook();
        instance.addStudent(s);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of printReport method, of class Gradebook.
     */
    @Test
    public void testPrintReport() {
        System.out.println("printReport");
        Gradebook instance = new Gradebook();
        instance.printReport();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findTopStudent method, of class Gradebook.
     */
    @Test
    public void testFindTopStudent() {
        System.out.println("findTopStudent");
        Gradebook instance = new Gradebook();
        Student expResult = null;
        Student result = instance.findTopStudent();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByName method, of class Gradebook.
     */
    @Test
    public void testSearchByName() {
        System.out.println("searchByName");
        String name = "";
        Gradebook instance = new Gradebook();
        Student expResult = null;
        Student result = instance.searchByName(name);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
