package com.sap.conn.jco;

import java.util.Properties;

/**
 * Mock of the JCo destination. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultDestination.
 */
public interface JCoDestination {

	/**
	 * Performs the logon against the mock system
	 */
	void ping() throws JCoException;

	JCoRepository getRepository() throws JCoException;

	String getDestinationName();

	Properties getProperties();

}
