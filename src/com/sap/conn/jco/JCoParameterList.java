package com.sap.conn.jco;

/**
 * Mock of the JCo parameter list. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultParameterList.
 */
public interface JCoParameterList extends JCoRecord {

	JCoParameterFieldIterator getParameterFieldIterator();

}
