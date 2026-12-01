package com.sap.conn.jco.rt;

import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoFunctionTemplate;
import com.sap.conn.jco.JCoRepository;

import de.jlo.sapjco.mock.MockSystem;

/**
 * Mock implementation of JCoRepository
 */
public class DefaultRepository implements JCoRepository {

	private final JCoDestination destination;

	public DefaultRepository(JCoDestination destination) {
		this.destination = destination;
	}

	@Override
	public JCoFunctionTemplate getFunctionTemplate(String name) throws JCoException {
		MockSystem.getInstance().logon(destination.getProperties());
		if (MockSystem.isFunctionAvailable(name)) {
			return new DefaultFunctionTemplate(name);
		} else {
			return null;
		}
	}

	@Override
	public JCoFunction getFunction(String name) throws JCoException {
		JCoFunctionTemplate t = getFunctionTemplate(name);
		return t != null ? t.getFunction() : null;
	}

}
