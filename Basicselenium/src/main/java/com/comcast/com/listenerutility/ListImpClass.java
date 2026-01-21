package com.comcast.com.listenerutility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListImpClass implements ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onStart(suite);

	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

}

// public void onStart(ISuite suite) {
//	 System.out.println("report configuration");
// }
// public void onFinish(ISuite suite) {
//	 System.out.println("report backup");
//  }
// public void onTestStart(ITestResult  result) {
//	 System.out.println("===>"+ result.getmethod().getmethodName()+">===START==");
//	 
// }
// public void onTestSuccess(ITestResult result) {
//	 System.out.println("===>"+ result.getmethod().getmethodName()+">===END==");
// }
// public void onTestFailure(ITestResult result) {
//	String testName = result.getmethod().getmethodName();
//	EventFiringWebDriver edriver= new EventFiringWebDriver(driver);
//	File SrcFile = edriver.getScreenshotAs(OutputType.FILE);
//	File Utils.copyFile(SrcFile,newFile("./screenshot/"+testName+"+"+time+".png"));
//	}
// catch (IOException e) {
//	 e.printStackTrace();
// }
//}
//public void onTestSkipped (ITestResult result) {
//
//}
//public void onTestFaildButwithinSuccessPesrcentage(ITestResult result) {
//}
//public void onStart(ITestContext context){
//}
//}