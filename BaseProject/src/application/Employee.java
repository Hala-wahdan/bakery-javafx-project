package application;

import java.time.Year;

import javafx.collections.ObservableList;

public class Employee {
	private int employeeId, branchesId, nameId, addressId;
	private String phoneNumber, certificate, jobType, experience, Address, Name;
	private Year yearOfEmployment;
	static ObservableList<ADDRESS> addressList;
	static ObservableList<EmployeeName> NameList;
	static int autoIncrement = 0;
	
	public Employee(int employeeId, int branchesId, int nameId, int addressId, String phoneNumber,
			Year yearOfEmployment, String certificate, String jobType, String experience) {
		if(autoIncrement<employeeId)
			autoIncrement = employeeId;
		this.employeeId = employeeId;
		this.branchesId = branchesId;
		this.nameId = nameId;
		this.addressId = addressId;
		this.phoneNumber = phoneNumber;
		this.yearOfEmployment = yearOfEmployment;
		this.certificate = certificate;
		this.jobType = jobType;
		this.experience = experience;

		for (int i = 0; i < addressList.size(); i++) {
			if (addressId == addressList.get(i).getId()) {
				this.Address = addressList.get(i).toString();
				break;
			}
		}
		
		for (int i = 0; i < NameList.size(); i++) {
			if (nameId == NameList.get(i).getNameId()) {
				this.Name = NameList.get(i).toString();
				break;
			}
		}
	}
	
	
	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public int getBranchesId() {
		return branchesId;
	}

	public void setBranchesId(int branchesId) {
		this.branchesId = branchesId;
	}

	public int getNameId() {
		return nameId;
	}

	public void setNameId(int nameId) {
		this.nameId = nameId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Year getYearOfEmployment() {
		return yearOfEmployment;
	}

	public void setYearOfEmployment(Year yearOfEmployment) {
		this.yearOfEmployment = yearOfEmployment;
	}

	public String getCertificate() {
		return certificate;
	}

	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public static int getAutoIncrement() {
		return ++autoIncrement;
	}


	public static void setAutoIncrement(int autoIncrement) {
		Employee.autoIncrement = autoIncrement;
	}


	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", branchesId=" + branchesId + ", nameId=" + nameId
				+ ", addressId=" + addressId + ", phoneNumber=" + phoneNumber + ", certificate=" + certificate
				+ ", jobType=" + jobType + ", experience=" + experience + ", yearOfEmployment=" + yearOfEmployment
				+ "]";
	}
}
