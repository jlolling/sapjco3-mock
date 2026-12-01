package com.sap.conn.jco.rt;

import com.sap.conn.jco.JCoField;

/**
 * Mock implementation of JCoField
 */
public class DefaultField implements JCoField {

	private final String name;
	private Object value;

	public DefaultField(String name) {
		this.name = name;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public Object getValue() {
		return value;
	}

	@Override
	public void setValue(Object value) {
		this.value = value;
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof DefaultField) {
			return ((DefaultField) o).name.equals(name);
		} else {
			return false;
		}
	}

}
