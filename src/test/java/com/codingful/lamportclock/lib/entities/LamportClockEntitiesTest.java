package com.codingful.lamportclock.lib.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.codingful.lamportclock.lib.Service;

class LamportClockEntitiesTest {

	@Test
	void test() {
		EntityA ea = new EntityA("prop_value");
		Service svcA = new Service(ea);
		
		EntityARepository repoa = new EntityARepository();
		repoa.updateEntityA(ea);
		repoa.updateEntityA(ea);
		
		Service.ServiceResult resA = svcA.remoteWriteOperation(ea, ea.getVersion());
		repoa.updateEntityA(ea, resA.version());
		
		repoa.updateEntityA(ea);
		
		Service svcB = new Service(ea);
		Service.ServiceResult resB = svcB.remoteWriteOperation(ea, ea.getVersion());
		repoa.updateEntityA(ea, resB.version());

		assertEquals(8, ea.getVersion());
	}
	
}
