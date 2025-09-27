package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.pageClasses.AddSupplier;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil 
{
	String fileinputpath = "./DataTables/ERPData.xlsx";
	String supplierResults = "./DataTables/Supplier.xlsx";
	String customerResults = "./DataTables/Customer.xlsx";
	ExtentReports reports;
	ExtentTest logger;
	ExcelFileUtil xl;
	@Test
	public void verify_Supplier() throws Throwable
	{
		//generate Extent reports
		reports = new ExtentReports("./target/ExtentReports/Erp.html");
		xl = new ExcelFileUtil(fileinputpath);
		int rc = xl.rowCount("supplierdata");
		Reporter.log("Number of rows in supplier sheet"+rc,true);
		for(int i=1;i<=rc;i++)
		{
			logger = reports.startTest("verify supplier");
			logger.assignAuthor("sachin");
			String sname = xl.getCelldata("supplierdata", i, 0);
			String address = xl.getCelldata("supplierdata", i, 1);
			String city = xl.getCelldata("supplierdata", i, 2);
			String country = xl.getCelldata("supplierdata", i, 3);
			String cperson = xl.getCelldata("supplierdata", i, 4);
			String pnumber = xl.getCelldata("supplierdata", i, 5);
			String email = xl.getCelldata("supplierdata", i, 6);
			String mnumber = xl.getCelldata("supplierdata", i, 7);
			String notes = xl.getCelldata("supplierdata", i, 8);
			AddSupplier sup = PageFactory.initElements(driver,AddSupplier.class);
			boolean res = sup.validate_supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
			logger.log(LogStatus.INFO,sname+"  "+address+"   "+city+"    "+country+"    "+cperson+"   "+pnumber+"       "+email+"   "+mnumber+"  "+notes);
			if(res)
			{
				logger.log(LogStatus.PASS, "Add supplier Success");
				xl.setCelldata("supplierdata", i, 9, "Pass", supplierResults);
			}
			else
			{
				logger.log(LogStatus.FAIL, "Add supplier Unsuccess");
				xl.setCelldata("supplierdata", i, 9,"Fail", supplierResults);
			}
			reports.endTest(logger);
			reports.flush();
			
		}
		
	}
	
	
	

}
