package com.sap.conn.jco;

/**
 * Mock of the JCo function template. Like in the real JCo this is an interface,
 * the mock implementation is com.sap.conn.jco.rt.DefaultFunctionTemplate.
 */
public interface JCoFunctionTemplate {

	JCoFunction getFunction();

}
