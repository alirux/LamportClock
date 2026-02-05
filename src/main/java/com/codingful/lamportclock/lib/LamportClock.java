package com.codingful.lamportclock.lib;

import java.util.concurrent.atomic.AtomicLong;

public class LamportClock {

	private final AtomicLong clock = new AtomicLong(1);
	
	public LamportClock() {	}
	
	public LamportClock(long initial) {
		clock.set(initial);
	}
	
	public long tick(long requestedClock) {
		return clock.accumulateAndGet(requestedClock, (actual, requested) -> Long.max(actual, requested) + 1);
	}
	
	public long getClock() {
        return clock.get();
    }
	
	public void setClock(long newClock) {
		clock.set(newClock);
	}
	
}
