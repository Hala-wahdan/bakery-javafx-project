package application;



public class EmployeeName {
	private int nameId;
	private String firstName, midName, lastName;
	private static int AutoIncrementNameId = 0;

	public EmployeeName(int nameId, String firstName, String midName, String lastName) {
		if(AutoIncrementNameId<nameId)
			AutoIncrementNameId=nameId;
		this.nameId = nameId;
		this.firstName = firstName;
		this.midName = midName;
		this.lastName = lastName;
	}

	public int getNameId() {
		return nameId;
	}

	public void setNameId(int nameId) {
		this.nameId = nameId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMidName() {
		return midName;
	}

	public void setMidName(String midName) {
		this.midName = midName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public static int getAutoIncrementNameId() {
		return ++AutoIncrementNameId;
	}

	public static void setAutoIncrementNameId(int autoIncrementNameId) {
		AutoIncrementNameId = autoIncrementNameId;
	}
	

	@Override
	public String toString() {
		return firstName + " " + midName + " " + lastName;
	}

	
}

