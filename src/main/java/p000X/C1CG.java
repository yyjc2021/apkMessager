package p000X;

/* renamed from: X.1CG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1CG extends Thread {
    public static final String __redex_internal_original_name = "RetryOutOfThreadsThread";

    @Override // java.lang.Thread
    public synchronized void start() {
        int i = 0;
        while (true) {
            try {
                super.start();
            } catch (OutOfMemoryError e) {
                if (isAlive()) {
                    throw e;
                }
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                if (!C24750yX.A0W("pthread_create", 1, message) || !message.endsWith("failed: Try again")) {
                    throw e;
                }
                if (i >= 3) {
                    OutOfMemoryError outOfMemoryError = new OutOfMemoryError(AbstractC10760Rg.A0h(e.getMessage(), " JavaThreads:", Thread.activeCount()));
                    outOfMemoryError.initCause(e);
                    throw outOfMemoryError;
                }
                if (i > 0) {
                    try {
                        Thread.sleep(i * 500);
                    } catch (InterruptedException e2) {
                        throw AnonymousClass001.A0U(e2);
                    }
                }
                i++;
            }
        }
    }
}
