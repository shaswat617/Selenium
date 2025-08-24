package Analyzer;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MyTest {
    @Test(retryAnalyzer = Analyzer.RetryAnalyzer.class)
    public void test1(){
        Assert.assertEquals(false,false);
    }

    @Test
    public void test2(){
        Assert.assertEquals(true,true);
    }

}
