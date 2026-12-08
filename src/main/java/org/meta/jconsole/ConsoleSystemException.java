package org.meta.jconsole;

import java.io.PrintStream;
import java.io.PrintWriter;

/**
 * @author Niraj Juneja
 */
public class ConsoleSystemException extends java.lang.RuntimeException {
	private final Throwable embeddedException;

	/** Creates new ConsoleSystemException */
	public ConsoleSystemException() {
		super();
		embeddedException = null;
	}

	/**
	 *
	 * @param str
	 */
	public ConsoleSystemException(String str) {
		super(str);
		embeddedException = null;
	}

	/**
	 *
	 * @param str
	 * @param t
	 */
	public ConsoleSystemException(String str, Throwable t) {
		super(str);
		embeddedException = t;
	}

	@Override
	public void printStackTrace() {
		if (embeddedException == null) {
			super.printStackTrace();

			return;
		}

		System.err.println(this.getClass().getName() + ": " + this.getMessage());
		embeddedException.printStackTrace();
	}

	@Override
	public void printStackTrace(PrintStream s) {
		if (embeddedException == null) {
			super.printStackTrace(s);

			return;
		}

		s.println(this.getClass().getName() + ": " + this.getMessage());
		embeddedException.printStackTrace(s);
	}

	@Override
	public void printStackTrace(PrintWriter s) {
		if (embeddedException == null) {
			super.printStackTrace(s);

			return;
		}

		s.println(this.getClass().getName() + ": " + this.getMessage());
		embeddedException.printStackTrace(s);
	}
}


//~ Formatted by Jindent --- http://www.jindent.com
