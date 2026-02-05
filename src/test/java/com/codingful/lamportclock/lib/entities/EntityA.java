package com.codingful.lamportclock.lib.entities;

public class EntityA {
	
	private String property;
	
	private long version = 1;

	public EntityA(String property) {
		super();
		this.property = property;
	}
	
	public EntityA(String property, long version) {
		super();
		this.property = property;
		this.version = version;
	}
	
	public String getProperty() {
		return property;
	}

	public long getVersion() {
		return version;
	}

	public void setVersion(long version) {
		this.version = version;
	}
	
}
