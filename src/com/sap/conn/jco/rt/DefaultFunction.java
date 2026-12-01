package com.sap.conn.jco.rt;

import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoParameterList;

import de.jlo.sapjco.mock.MockSystem;

/**
 * Mock implementation of JCoFunction
 */
public class DefaultFunction implements JCoFunction {

	private final String name;
	private final JCoParameterList importParameterList = new DefaultParameterList();
	private final JCoParameterList exportParameterList = new DefaultParameterList();
	private final JCoParameterList tableParameterList = new DefaultParameterList();

	public DefaultFunction(String name) {
		this.name = name;
	}

	@Override
	public JCoParameterList getImportParameterList() {
		return importParameterList;
	}

	@Override
	public JCoParameterList getExportParameterList() {
		return exportParameterList;
	}

	@Override
	public JCoParameterList getTableParameterList() {
		return tableParameterList;
	}

	@Override
	public void execute(JCoDestination dest) throws JCoException {
		if (dest == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		MockSystem system = MockSystem.getInstance();
		system.logon(dest.getProperties());
		system.execute(this, dest.getProperties().getProperty("jco.client.client"));
	}

	@Override
	public String getName() {
		return name;
	}

}
