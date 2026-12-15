package ex2;

import java.util.Properties;

public class Configuration {
	private int interval;
	private int duration;
	private int departure;

	public int getInterval() {
		return interval;
	}

	public int getDuration() {
		return duration;
	}

	public int getDeparture() {
		return departure;
	}

	public void load(Properties props) throws ConfigurationException {
		int newInterval = readPositiveInt(props, "interval", "monitor interval");
		int newDuration = readMultiple(props, "duration", "duration", newInterval);
		int newDeparture = readMultiple(props, "departure", "departure offset", newInterval);

		interval = newInterval;
		duration = newDuration;
		departure = newDeparture;
	}

	private int readMultiple(Properties props, String key, String label, int base)
			throws ConfigurationException {
		int value = readPositiveInt(props, key, label);
		if (value % base != 0) {
			throw new ConfigurationException(key + " % interval");
		}
		return value;
	}

	private int readPositiveInt(Properties props, String key, String label)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null) {
			throw new ConfigurationException(label);
		}
		int value;
		try {
			value = Integer.parseInt(valueString);
		} catch (NumberFormatException e) {
			throw new ConfigurationException(label, e);
		}
		if (value <= 0) {
			throw new ConfigurationException(label + " > 0");
		}
		return value;
	}
}
