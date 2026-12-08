package org.meta.jconsole;

/**
 *
 * @author mark
 */
public class HistoryEntry {
	/**
	 *
	 */
	protected String cmdString;
	/**
	 *
	 */
	protected ConsoleCommand cmd;
	/**
	 *
	 */
	protected String[] args;

	/**
	 *
	 * @param aCmdString
	 * @param aCmd
	 * @param args
	 */
	public HistoryEntry(String aCmdString, ConsoleCommand aCmd, String[] args) {
		cmdString=aCmdString;
		cmd=aCmd;
		this.args=args;
	}
	/**
	 *
	 * @return
	 */
	public ConsoleCommand getCommand() {
		return cmd;
	}
	/**
	 *
	 * @return
	 */
	public String[] getArgs() {
		return args;
	}
	@Override
	public String toString() {
		return cmdString;
	}
}
