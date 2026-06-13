package application;

public class LOCATION {
	
	private int id;
	private String STREET, CITY, COUNTRY;
	private static int AutoIncrement = 0;

	public LOCATION(int id, String STREET, String CITY, String COUNTRY) {
		if(AutoIncrement < id)
			AutoIncrement = id;
		this.id = id;
		this.STREET = STREET;
		this.CITY = CITY;
		this.COUNTRY = COUNTRY;
	}

	public String getSTREET() {
		return STREET;
	}

	public void setSTREET(String sTREET) {
		STREET = sTREET;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		CITY = cITY;
	}

	public String getCOUNTRY() {
		return COUNTRY;
	}

	public void setCOUNTRY(String cOUNTRY) {
		COUNTRY = cOUNTRY;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public static int getAutoIncrement() {
		return ++AutoIncrement;
	}

	public static void setAutoIncrement(int autoIncrement) {
		AutoIncrement = autoIncrement;
	}

	@Override
	public String toString() {
		return  STREET + ", " + CITY + ", " + COUNTRY ;
	}
	


}
