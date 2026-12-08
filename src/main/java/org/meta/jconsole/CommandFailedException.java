package org.meta.jconsole;

import java.io.PrintStream;
import java.io.PrintWriter;

/**
 *
 * @author mark
 */
public class CommandFailedException extends RuntimeException {
	private final Throwable embeddedException;

	/**
	 *
	 */
	public CommandFailedException() {
		super();
		embeddedException = null;
	}
	/**
	 *
	 * @param m
	 */
	public CommandFailedException(String m) {
		super(m);
		embeddedException = null;
	}
	/**
	 *
	 * @param m
	 * @param t
	 */
	public CommandFailedException(String m, Throwable t) {
		super(m);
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
