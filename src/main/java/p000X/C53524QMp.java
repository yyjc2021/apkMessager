package p000X;

/* renamed from: X.QMp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53524QMp {
    public Thread A00 = Thread.currentThread();

    public void A00() {
        Thread threadCurrentThread = this.A00;
        if (threadCurrentThread == null) {
            threadCurrentThread = Thread.currentThread();
            this.A00 = threadCurrentThread;
        }
        if (Thread.currentThread() != threadCurrentThread) {
            throw AnonymousClass001.A0P("Wrong thread");
        }
    }
}
