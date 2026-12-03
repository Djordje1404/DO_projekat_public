package observer;

public interface CommandObserver {

	void updateCommandStackState(boolean canUndo, boolean canRedo);
}
