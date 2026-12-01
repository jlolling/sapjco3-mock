package com.sap.conn.jco.ext;

/**
 * Like in the real JCo this is an interface.
 */
public interface DestinationDataEventListener {

	void deleted(String destinationName);

	void updated(String destinationName);

}
