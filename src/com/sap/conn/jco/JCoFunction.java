package com.sap.conn.jco;

/**
 * Mock of the JCo function. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultFunction.
 */
public interface JCoFunction {

	JCoParameterList getImportParameterList();

	JCoParameterList getExportParameterList();

	JCoParameterList getTableParameterList();

	/**
	 * Logon and execute the function within the mock system
	 */
	void execute(JCoDestination dest) throws JCoException;

	String getName();

}
