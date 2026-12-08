package meta.utils;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.StringRefAddr;
import javax.sql.DataSource;

public class Jndi {

	private static final String type = "javax.sql.DataSource";
	private static final String factory = "org.apache.commons.dbcp.BasicDataSourceFactory";
	private static final String driverClassName = "com.mysql.jdbc.Driver";
	private static final String url = "jdbc:mysql://localhost:3306/d_all";
	private static final String username = "mark";
	private static final String password = "";
	private static final String resource = "jdbc/basic";

	private static InitialContext ic = null;
	private static DataSource ds = null;

	public static void setup() {
		try {
			System.setProperty(Context.INITIAL_CONTEXT_FACTORY,
					"com.sun.jndi.fscontext.RefFSContextFactory");
			System.setProperty(Context.PROVIDER_URL, "file:///tmp");
			ic = new InitialContext();

			Reference ref = new Reference(type, factory, null);
			ref.add(new StringRefAddr("driverClassName", driverClassName));
			ref.add(new StringRefAddr("url", url));
			ref.add(new StringRefAddr("username", username));
			ref.add(new StringRefAddr("password", password));
			ic.rebind(resource, ref);
			ds = (DataSource) ic.lookup(resource);
		} catch (NamingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static DataSource getDataSource() {
		if (ds == null) {
			setup();
		}
		return (ds);
	}

	public static void main(String[] args) {
		ClassLoader prevcl = Thread.currentThread().getContextClassLoader();
		System.out.println("prevcl is " + prevcl);
		// DataSource ds=getDataSource();
		// System.out.println("ds is "+ds);
	}
}
