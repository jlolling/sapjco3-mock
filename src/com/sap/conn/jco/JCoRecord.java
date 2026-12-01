package com.sap.conn.jco;

/**
 * Mock of the JCo record, the common super interface of JCoParameterList and JCoTable
 * (like in the real JCo).
 */
public interface JCoRecord {

	Object getValue(String name);

	String getString(String name);

	int getInt(String name);

	void setValue(String name, String value);

	void setValue(String name, int value);

	void setValue(String name, Object value);

	JCoTable getTable(String name);

}
