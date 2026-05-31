package com.jj.service;

import org.junit.*;

import java.util.Date;

public class CalculatorServiceTest {

    @BeforeClass
    public static void init() {
        System.out.println("before All testcases started at " + new Date());
    }

    @Before
    public  void beforeeach()
    {
        System.out.println("Before each test case ");
    }

    @Test(timeout = 2000)
    public void productTest() throws InterruptedException {
        int result = CalculatorService.product(10, 10);
        int expected = 100;
       // Thread.sleep(3000);
        Assert.assertEquals(expected, result);

    }

    @Test
    public void sumTest() {
        int sum = CalculatorService.sum(1, 2, 3, 4);
        Assert.assertEquals(10, sum);
    }

    @After
    public  void AfterEach()
    {
        System.out.println("After each test case ");
    }
    @AfterClass
    public static void cleanup() {
        System.out.println("After all testcases started at " + new Date());
        //System.out.println("After allclass testcases started at " + System.currentTimeMillis());
    }
}
