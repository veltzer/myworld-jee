package meta.utils;

import org.apache.commons.dbcp.BasicDataSource;

public class DataSource {
	static BasicDataSource bsd = null;
	private static final String driverClassName = "com.mysql.jdbc.Driver";
	private static final String url = "jdbc:mysql://localhost:3306/d_all";
	private static final String username = "mark";
	private static final String password = "";

	public static BasicDataSource getDataSource() {
		if (bsd == null) {
			bsd = new BasicDataSource();
			bsd.setDriverClassName(driverClassName);
			bsd.setUrl(url);
			bsd.setUsername(username);
			bsd.setPassword(password);
		}
		return bsd;
	}
}
