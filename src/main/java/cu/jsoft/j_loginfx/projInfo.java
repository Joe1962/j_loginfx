/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.jsoft.j_loginfx;

/**
 *
 * @author joe1962
 */
public class projInfo {

	// Lib constants:
	private static final String TITLE = "j_loginfx";
	private static final String VERSION = "1.1.4";
	private static final String BUILD = "261218.01";

	/**
	 * @return the TITLE
	 */
	public static String getTITLE() {
		return TITLE;
	}

	/**
	 * @return the VERSION
	 */
	public static String getVERSION() {
		return VERSION;
	}

	/**
	 * @return the BUILD
	 */
	public static String getBUILD() {
		return BUILD;
	}

	public static projInfo getInstance() {
		return infoHolder.INSTANCE;
	}

	private projInfo() {
	}

	private static class infoHolder {

		private static final projInfo INSTANCE = new projInfo();
	}

}
