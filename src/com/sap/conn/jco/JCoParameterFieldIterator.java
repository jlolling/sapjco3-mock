package com.sap.conn.jco;

/**
 * Mock of the JCo parameter field iterator. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultParameterFieldIterator.
 */
public interface JCoParameterFieldIterator {

	boolean hasNextField();

	JCoField nextField();

}
