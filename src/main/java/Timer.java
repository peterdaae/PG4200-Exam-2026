public class Timer {
    private long startTime;
    private long endTime;

    void startTimer() {
        startTime = System.nanoTime();
    }

    void stopTimer() {
        endTime = System.nanoTime();
    }

    long timeElapsedNanos(){
        return (endTime - startTime);
    }

    long timeElapsedMicros() {
        return (endTime - startTime) / 1000;
    }

    int timeElapsedMilliseconds(){
        return (int) ((endTime - startTime) / 1_000_000);
    }

}