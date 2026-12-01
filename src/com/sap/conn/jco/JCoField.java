package com.sap.conn.jco;

/**
 * Mock of the JCo field. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultField.
 */
public interface JCoField {

	String getName();

	Object getValue();

	void setValue(Object value);

}
