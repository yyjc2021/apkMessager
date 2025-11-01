package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.3ZU */
/* loaded from: classes2.dex */
public final class C3ZU implements Runnable {
    public static final String __redex_internal_original_name = "PrivateMaxEntriesMap$UpdateTask";
    public final int A00;
    public final C39241nA A01;
    public final /* synthetic */ ConcurrentMapC38041kn A02;

    public C3ZU(C39241nA c39241nA, ConcurrentMapC38041kn concurrentMapC38041kn, int i) {
        this.A02 = concurrentMapC38041kn;
        this.A00 = i;
        this.A01 = c39241nA;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentMapC38041kn concurrentMapC38041kn = this.A02;
        AtomicLong atomicLong = concurrentMapC38041kn.weightedSize;
        atomicLong.lazySet(atomicLong.get() + this.A00);
        C39241nA c39241nA = this.A01;
        C38051ko c38051ko = concurrentMapC38041kn.evictionDeque;
        if (c38051ko.A05(c39241nA) && c39241nA != c38051ko.A01) {
            C38051ko.A04(c39241nA, c38051ko);
            C38051ko.A03(c39241nA, c38051ko);
        }
        concurrentMapC38041kn.A04();
    }
}
