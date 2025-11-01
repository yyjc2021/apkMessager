package p000X;

/* loaded from: classes10.dex */
public final class QWU {
    public static final QWU A00 = new QWU();
    public volatile QWU next;
    public volatile Thread thread;

    public QWU() {
        AbstractC52838PuH abstractC52838PuH = REH.A00;
        Thread threadCurrentThread = Thread.currentThread();
        if (abstractC52838PuH instanceof C51564OvW) {
            this.thread = threadCurrentThread;
        } else {
            ((C51563OvV) abstractC52838PuH).A03.lazySet(this, threadCurrentThread);
        }
    }
}
