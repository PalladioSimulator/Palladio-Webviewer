package org.palladiosimulator.webviewer;

import java.util.UUID;

public class Util {
	public static String generateUUID() {
		return UUID.randomUUID().toString().replace("-", "").substring(0, 7);
	}
}
