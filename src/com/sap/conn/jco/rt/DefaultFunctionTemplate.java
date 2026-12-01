package com.sap.conn.jco.rt;

import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoFunctionTemplate;

/**
 * Mock implementation of JCoFunctionTemplate
 */
public class DefaultFunctionTemplate implements JCoFunctionTemplate {

	private final String name;

	public DefaultFunctionTemplate(String name) {
		this.name = name;
	}

	@Override
	public JCoFunction getFunction() {
		return new DefaultFunction(name);
	}

}
