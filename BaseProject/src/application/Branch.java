package application;

import javafx.collections.ObservableList;

public class Branch {
	
	private int branchId, NUM_OF_EMPLOYEES, LOCATION_ID;
	private String branchName, SUPERVISOR;
	private String location;
	static ObservableList<LOCATION> locations;
	private static int AutoIncrement;
	
	
	public Branch(int branchId, int nUM_OF_EMPLOYEES, int lOCATION_ID, String branchName, String sUPERVISOR) {
		if(AutoIncrement < branchId)
			AutoIncrement = branchId;
		this.branchId = branchId;
		NUM_OF_EMPLOYEES = nUM_OF_EMPLOYEES;
		LOCATION_ID = lOCATION_ID;
		this.branchName = branchName;
		SUPERVISOR= sUPERVISOR;
				
		for(int i=0; i< locations.size(); i++) {
			if(lOCATION_ID == locations.get(i).getId()) {
				location = locations.get(i).toString();
				break;
			}
		}
		
	}


	public int getBranchId() {
		return branchId;
	}


	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}


	public int getNUM_OF_EMPLOYEES() {
		return NUM_OF_EMPLOYEES;
	}


	public void setNUM_OF_EMPLOYEES(int nUM_OF_EMPLOYEES) {
		NUM_OF_EMPLOYEES = nUM_OF_EMPLOYEES;
	}


	public int getLOCATION_ID() {
		return LOCATION_ID;
	}


	public void setLOCATION_ID(int lOCATION_ID) {
		LOCATION_ID = lOCATION_ID;
	}


	public String getBranchName() {
		return branchName;
	}


	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}


	public String getSUPERVISOR() {
		return SUPERVISOR;
	}


	public void setSUPERVISOR(String sUPERVISOR) {
		SUPERVISOR = sUPERVISOR;
	}

	public String getLocation() {
		return location;
	}

	public static int getAutoIncrement() {
		return ++AutoIncrement;
	}


	public static void setAutoIncrement(int autoIncrement) {
		AutoIncrement = autoIncrement;
	}


	public void setLocation(String location) {
		this.location = location;
	}
	


}
