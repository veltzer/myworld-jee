package meta.utils;

import org.apache.commons.dbcp.BasicDataSource;

public class DataSource {
	static BasicDataSource bsd = null;
	private static final String DRIVER_CLASS_NAME = "com.mysql.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/d_all";
	private static final String USERNAME = "mark";
	private static final String PASSWORD = "";

	public static BasicDataSource getDataSource() {
		if (bsd == null) {
			bsd = new BasicDataSource();
			bsd.setDriverClassName(DRIVER_CLASS_NAME);
			bsd.setUrl(URL);
			bsd.setUsername(USERNAME);
			bsd.setPassword(PASSWORD);
		}
		return bsd;
	}
}
