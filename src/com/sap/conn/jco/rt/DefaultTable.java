package com.sap.conn.jco.rt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sap.conn.jco.JCoTable;

/**
 * Mock implementation of JCoTable. Like in the real JCo all tables are instances of this class.
 */
public class DefaultTable implements JCoTable {

	private int currentIndex = -1;
	private final List<Map<String, String>> resultset = new ArrayList<>();
	private final String name;

	public DefaultTable(String name) {
		this.name = name;
	}

	/**
	 * Not part of the JCoTable API, only used within the mock
	 */
	public String getName() {
		return name;
	}

	@Override
	public void appendRows(int count) {
		for (int i = 0; i < count; i++) {
			resultset.add(new HashMap<>());
		}
		// the pointer is set to the last appended row
		currentIndex = resultset.size() - 1;
	}

	@Override
	public void appendRow() {
		appendRows(1);
	}

	@Override
	public void firstRow() {
		currentIndex = 0;
	}

	@Override
	public boolean nextRow() {
		currentIndex++;
		return currentIndex < resultset.size();
	}

	@Override
	public void setRow(int index) {
		currentIndex = index;
	}

	@Override
	public int getRow() {
		return currentIndex;
	}

	@Override
	public void deleteAllRows() {
		resultset.clear();
		currentIndex = -1;
	}

	@Override
	public boolean isEmpty() {
		return resultset.isEmpty();
	}

	@Override
	public int getNumRows() {
		return resultset.size();
	}

	private Map<String, String> currentRow() {
		if (currentIndex < 0 || currentIndex >= resultset.size()) {
			throw new IndexOutOfBoundsException("Table " + name + ": row index " + currentIndex + " out of range (rows: " + resultset.size() + ")");
		}
		return resultset.get(currentIndex);
	}

	@Override
	public void setValue(String name, String value) {
		currentRow().put(name, value);
	}

	@Override
	public void setValue(String name, int value) {
		setValue(name, String.valueOf(value));
	}

	@Override
	public void setValue(String name, Object value) {
		setValue(name, value != null ? String.valueOf(value) : null);
	}

	@Override
	public Object getValue(String name) {
		return getString(name);
	}

	@Override
	public String getString(String name) {
		return currentRow().get(name);
	}

	@Override
	public int getInt(String name) {
		String v = getString(name);
		return v == null || v.trim().isEmpty() ? 0 : Integer.parseInt(v.trim());
	}

	/**
	 * Nested tables are not supported by the mock
	 */
	@Override
	public JCoTable getTable(String name) {
		throw new UnsupportedOperationException("Nested tables are not supported by the mock");
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < resultset.size(); i++) {
			sb.append(i);
			sb.append(": ");
			sb.append(resultset.get(i));
			sb.append("\n");
		}
		return sb.toString();
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof DefaultTable) {
			return ((DefaultTable) o).name.equals(name);
		} else {
			return false;
		}
	}

}
