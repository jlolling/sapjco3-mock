package com.sap.conn.jco.rt;

import java.util.List;

import com.sap.conn.jco.JCoField;
import com.sap.conn.jco.JCoParameterFieldIterator;

/**
 * Mock implementation of JCoParameterFieldIterator
 */
public class DefaultParameterFieldIterator implements JCoParameterFieldIterator {

	private final List<? extends JCoField> parameters;
	private int index = 0;

	public DefaultParameterFieldIterator(List<? extends JCoField> list) {
		this.parameters = list;
	}

	@Override
	public boolean hasNextField() {
		return index < parameters.size();
	}

	@Override
	public JCoField nextField() {
		return parameters.get(index++);
	}

}
