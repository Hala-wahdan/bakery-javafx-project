package application;

public class ADDRESS {
	private int id;
	private String STREET, CITY;
	private static int AutoIncrement = 0;

	public ADDRESS(int id, String sTREET, String cITY) {
		if(AutoIncrement<id) 
			AutoIncrement = id;
		this.id = id;
		STREET = sTREET;
		CITY = cITY;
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
		return  STREET + ", " + CITY ;
	}
	

}
