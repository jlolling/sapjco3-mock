package com.sap.conn.jco.rt;

import java.util.Properties;

import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoRepository;

import de.jlo.sapjco.mock.MockSystem;

/**
 * Mock implementation of JCoDestination
 */
public class DefaultDestination implements JCoDestination {

	private final String name;
	private final Properties properties;

	public DefaultDestination(String name, Properties properties) {
		this.name = name;
		this.properties = new Properties();
		this.properties.putAll(properties);
	}

	@Override
	public void ping() throws JCoException {
		MockSystem.getInstance().logon(properties);
	}

	@Override
	public JCoRepository getRepository() throws JCoException {
		MockSystem.getInstance().logon(properties);
		return new DefaultRepository(this);
	}

	@Override
	public String getDestinationName() {
		return name;
	}

	@Override
	public Properties getProperties() {
		Properties copy = new Properties();
		copy.putAll(properties);
		return copy;
	}

}
