package com.sap.conn.jco;

/**
 * Mock of the JCo table. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultTable.
 */
public interface JCoTable extends JCoRecord {

	void appendRows(int count);

	void appendRow();

	void firstRow();

	/**
	 * Move to the next row
	 * @return true if the pointer is still within the table
	 */
	boolean nextRow();

	void setRow(int index);

	int getRow();

	void deleteAllRows();

	boolean isEmpty();

	int getNumRows();

}
