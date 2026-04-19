public class Timer {
    private long startTime;
    private long endTime;

    void startTimer() {
        startTime = System.nanoTime();
    }

    void stopTimer() {
        endTime = System.nanoTime();
    }

    long timeElapsedMicros() {
        return (endTime - startTime) / 1000;
    }

}