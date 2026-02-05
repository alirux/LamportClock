package com.codingful.lamportclock.lib;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LamportClockServicesTest {

	@Test
	void servicesAndClientWorkInSequence() {
		Service sa = new Service("sa_0");
		Service sb = new Service("sb_0");
		
		LamportClock clientClock = new LamportClock();
		
		Service.ServiceResult resA = sa.remoteWriteOperation("sa_1", clientClock.getClock());
		clientClock.setClock(resA.version());
		
		Service.ServiceResult resB = sb.remoteWriteOperation("sb_1", clientClock.getClock());
		clientClock.setClock(resB.version());
		
		assertEquals(2, resA.version());
		assertEquals("sa_1", resA.result());
		assertEquals(3, resB.version());
		assertEquals("sb_1", resB.result());
		assertEquals(3, clientClock.getClock());
	}
	
}
