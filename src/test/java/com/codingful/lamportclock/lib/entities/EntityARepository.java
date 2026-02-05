package com.codingful.lamportclock.lib.entities;

import com.codingful.lamportclock.lib.LamportClock;

public class EntityARepository {

	private LamportClock clock = new LamportClock();
	
	public void updateEntityA(EntityA e) {
		long newVersion = clock.tick(e.getVersion());
		e.setVersion(newVersion);
		// Persist the entity and the clock...
	}

	public void updateEntityA(EntityA e, long version) {
		long newVersion = clock.tick(version);
		e.setVersion(newVersion);
		// Persist the entity and the clock...
	}
}
