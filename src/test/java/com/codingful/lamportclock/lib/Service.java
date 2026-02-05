package com.codingful.lamportclock.lib;

public class Service {

	public record ServiceResult(Object result, long version) {}
	
	private LamportClock clock = new LamportClock();
	
	private Object state;
	
	public Service(Object state) {
		super();
		this.state = state;
	}

	public synchronized ServiceResult remoteWriteOperation(Object newState, long requestClock) {
		state = newState;
		return new ServiceResult(state, clock.tick(requestClock));
	}
}
