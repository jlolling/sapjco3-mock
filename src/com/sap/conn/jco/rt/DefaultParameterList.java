package com.sap.conn.jco.rt;

import java.util.ArrayList;
import java.util.List;

import com.sap.conn.jco.JCoParameterFieldIterator;
import com.sap.conn.jco.JCoParameterList;
import com.sap.conn.jco.JCoTable;

/**
 * Mock implementation of JCoParameterList
 */
public class DefaultParameterList implements JCoParameterList {

	private final List<DefaultField> fields = new ArrayList<>();

	private DefaultField getOrCreateField(String name) {
		DefaultField f = getField(name);
		if (f == null) {
			f = new DefaultField(name);
			fields.add(f);
		}
		return f;
	}

	private DefaultField getField(String name) {
		for (DefaultField f : fields) {
			if (f.getName().equals(name)) {
				return f;
			}
		}
		return null;
	}

	@Override
	public void setValue(String name, Object value) {
		getOrCreateField(name).setValue(value);
	}

	@Override
	public void setValue(String name, String value) {
		setValue(name, (Object) value);
	}

	@Override
	public void setValue(String name, int value) {
		setValue(name, (Object) Integer.valueOf(value));
	}

	@Override
	public Object getValue(String name) {
		DefaultField f = getField(name);
		return f != null ? f.getValue() : null;
	}

	@Override
	public String getString(String name) {
		Object v = getValue(name);
		return v != null ? String.valueOf(v) : null;
	}

	@Override
	public int getInt(String name) {
		Object v = getValue(name);
		if (v instanceof Number) {
			return ((Number) v).intValue();
		}
		String s = v != null ? String.valueOf(v).trim() : null;
		return s == null || s.isEmpty() ? 0 : Integer.parseInt(s);
	}

	@Override
	public JCoTable getTable(String name) {
		DefaultField f = getOrCreateField(name);
		JCoTable t = (JCoTable) f.getValue();
		if (t == null) {
			t = new DefaultTable(name);
			f.setValue(t);
		}
		return t;
	}

	@Override
	public JCoParameterFieldIterator getParameterFieldIterator() {
		return new DefaultParameterFieldIterator(fields);
	}

}
