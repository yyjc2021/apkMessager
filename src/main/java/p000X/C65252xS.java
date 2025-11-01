package p000X;

/* renamed from: X.2xS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65252xS extends C4CC implements InterfaceC50852OfO {
    public boolean A00;

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        synchronized (this) {
            this.A00 = true;
        }
        super.run();
    }
}
