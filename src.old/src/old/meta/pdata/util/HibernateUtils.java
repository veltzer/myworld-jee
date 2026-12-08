package meta.pdata.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.AnnotationConfiguration;

public class HibernateUtils {

	private static final SessionFactory SESSION_FACTORY = build();

	// Whatever stops the session factory from being built is reported and
	// fails the class initialization.
	@SuppressWarnings("checkstyle:IllegalCatch")
	private static SessionFactory build() {
		try {
			return new AnnotationConfiguration()
					.buildSessionFactory();
		} catch (Throwable ex) {
			// Make sure you log the exception, as it might be swallowed
			System.err.println("Initial SessionFactory creation failed." + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static SessionFactory getSessionFactory() {
		return SESSION_FACTORY;
	}
}
