package com.sap.conn.jco;

/**
 * Mock of the JCo repository. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultRepository.
 */
public interface JCoRepository {

	/**
	 * Like the real JCo it returns null if the function module does not exist
	 */
	JCoFunctionTemplate getFunctionTemplate(String name) throws JCoException;

	JCoFunction getFunction(String name) throws JCoException;

}
