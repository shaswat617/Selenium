package TestNgScreenShotListener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

import static TestNgScreenShotListener.P2BaseClass.failed;

public class P3CustomListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result)
    {
        try
        {
            failed(result.getMethod().getMethodName());
        }
        catch (IOException e)
        {
            throw  new RuntimeException(e);
        }
    }
}
