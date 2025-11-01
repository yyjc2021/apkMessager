package p000X;

/* renamed from: X.3Yf */
/* loaded from: classes2.dex */
public final class RunnableC73313Yf implements Runnable {
    public static final String __redex_internal_original_name = "PrivateMaxEntriesMap$RemovalTask";
    public final C39241nA A00;
    public final /* synthetic */ ConcurrentMapC38041kn A01;

    public RunnableC73313Yf(C39241nA c39241nA, ConcurrentMapC38041kn concurrentMapC38041kn) {
        this.A01 = concurrentMapC38041kn;
        this.A00 = c39241nA;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentMapC38041kn concurrentMapC38041kn = this.A01;
        C38051ko c38051ko = concurrentMapC38041kn.evictionDeque;
        C39241nA c39241nA = this.A00;
        if (c38051ko.A05(c39241nA)) {
            C38051ko.A04(c39241nA, c38051ko);
        }
        concurrentMapC38041kn.A05(c39241nA);
    }
}
