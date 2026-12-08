package meta.utils;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.StringRefAddr;
import javax.sql.DataSource;

public class Jndi {

	private static final String TYPE = "javax.sql.DataSource";
	private static final String FACTORY = "org.apache.commons.dbcp.BasicDataSourceFactory";
	private static final String DRIVER_CLASS_NAME = "com.mysql.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/d_all";
	private static final String USERNAME = "mark";
	private static final String PASSWORD = "";
	private static final String RESOURCE = "jdbc/basic";

	private static InitialContext ic = null;
	private static DataSource ds = null;

	public static void setup() {
		try {
			System.setProperty(Context.INITIAL_CONTEXT_FACTORY,
					"com.sun.jndi.fscontext.RefFSContextFactory");
			System.setProperty(Context.PROVIDER_URL, "file:///tmp");
			ic = new InitialContext();

			Reference ref = new Reference(TYPE, FACTORY, null);
			ref.add(new StringRefAddr("driverClassName", DRIVER_CLASS_NAME));
			ref.add(new StringRefAddr("url", URL));
			ref.add(new StringRefAddr("username", USERNAME));
			ref.add(new StringRefAddr("password", PASSWORD));
			ic.rebind(RESOURCE, ref);
			ds = (DataSource) ic.lookup(RESOURCE);
		} catch (NamingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static DataSource getDataSource() {
		if (ds == null) {
			setup();
		}
		return ds;
	}

	public static void main(String[] args) {
		ClassLoader prevcl = Thread.currentThread().getContextClassLoader();
		System.out.println("prevcl is " + prevcl);
		// DataSource ds=getDataSource();
		// System.out.println("ds is "+ds);
	}
}
