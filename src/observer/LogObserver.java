package observer;

import java.util.List;

public interface LogObserver {

	void addLogEntry(String logEntry);
	
	void setLogEntries(List<String> logEntries);
	
	void clearLog();
}
