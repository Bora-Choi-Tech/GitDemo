package test;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//git commit2 
//ITestListner interface with implements TestNG listers 
public class Listeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(
	            "=========================================START: " + result.getName() + 
	            " | Thread: " + Thread.currentThread().getName()
	        );
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("!!!!!!성공!!!!!!");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("!!!!!!실패!!!!!!  ====>" + result.getName());
		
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

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

}
