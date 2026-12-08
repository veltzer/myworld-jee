package org.meta.progress;

/**
 * This is a progress event
 * @author mark
 */
public class ProgressEvent {

	protected Progress progress;

	/**
	 *
	 */
	protected String message;

	/**
	 *
	 */
	protected int units;

	/**
	 * The type of the event
	 */
	protected Type type;

	/**
	 *
	 * @param type the type of the event
	 */
	public ProgressEvent(Type itype,Progress iprogress) {
		type=itype;
		progress=iprogress;
	}


	public Progress getProgress() {
		return progress;
	}
	/**
	 *
	 * @return
	 */
	public String getMessage() {
		return message;
	}

	/**
	 *
	 * @param str
	 */
	public void setMessage(String imessage) {
		message = imessage;
	}

	/**
	 *
	 */
	public enum Type {
		/**
		 *
		 */
		INIT,
		/**
		 *
		 */
		FINI,
		/**
		 *
		 */
		WORK,
		/**
		 *
		 */
		REPORT,
		/**
		 *
		 */
		STARTL,
		/**
		 *
		 */
		ENDL,
		/**
		 *
		 */
		PRINT
	, 	PRINTLN}
	/**
	 *
	 * @return
	 */
	public int getUnits() {
		return units;
	}

	/**
	 *
	 * @param units
	 */
	public void setUnits(int units) {
		this.units = units;
	}

	/**
	 *
	 * @return
	 */
	public Type getType() {
		return type;
	}
}
