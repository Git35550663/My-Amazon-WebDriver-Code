package Reports;

//import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReports {

    static ExtentReports extentReports;

    public static ExtentReports get()
    {
        if (extentReports == null) 
        {
        
        	ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReports.html");
            extentReports = new ExtentReports();
          //  extentReports.attachReporter(reporter);
        }
        return extentReports;  
    }
}