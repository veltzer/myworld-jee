package meta.utils;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.configuration.DatabaseConfiguration;

public class Config {
	private static Configuration config = null;
	private static final String TABLE = "t_option";
	private static final String COL_KEY = "f_name";
	private static final String COL_VAL = "f_value";

	public static Configuration getConfig() {
		if (config != null) {
			return config;
		} else {
			config = new DatabaseConfiguration(DataSource.getDataSource(),
					TABLE, COL_KEY, COL_VAL);
			/*
			 * ConfigurationFactory factory = new
			 * ConfigurationFactory("config.xml"); try { config =
			 * factory.getConfiguration(); } catch (ConfigurationException e) {
			 * e.printStackTrace(); }
			 */
			return config;
		}
	}

	public static void main(String[] args) {
		boolean b = Config.getConfig().getBoolean("property");
		System.out.println("b is " + b);
	}
}
