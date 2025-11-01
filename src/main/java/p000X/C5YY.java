package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5YY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YY implements C4JI {
    public final AtomicInteger A02 = new AtomicInteger(0);
    public final AtomicInteger A01 = new AtomicInteger(0);
    public final AtomicInteger A00 = new AtomicInteger(0);
    public final AtomicInteger A06 = new AtomicInteger(0);
    public final AtomicInteger A04 = new AtomicInteger(0);
    public final AtomicInteger A05 = new AtomicInteger(0);
    public final AtomicInteger A03 = new AtomicInteger(0);

    private final void A00(long j, long j2) {
        AtomicInteger atomicInteger = this.A01;
        long j3 = j2 - j;
        if (j3 > 1000) {
            atomicInteger.incrementAndGet();
        }
        AtomicInteger atomicInteger2 = this.A06;
        if (j3 > 500) {
            atomicInteger2.incrementAndGet();
        }
        AtomicInteger atomicInteger3 = this.A04;
        if (j3 > 1000) {
            atomicInteger3.incrementAndGet();
        }
        AtomicInteger atomicInteger4 = this.A05;
        if (j3 > 3000) {
            atomicInteger4.incrementAndGet();
        }
        AtomicInteger atomicInteger5 = this.A03;
        if (j3 > 10000) {
            atomicInteger5.incrementAndGet();
        }
    }

    @Override // p000X.C4JI
    public void C8p(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j, long j2) {
        if (j == -1 || j2 == -1) {
            return;
        }
        A00(j, j2);
    }

    @Override // p000X.C4JI
    public void C8q(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j) {
        this.A01.incrementAndGet();
        this.A00.incrementAndGet();
    }

    @Override // p000X.C4JI
    public void C8r(CallerContext callerContext, ContextChain contextChain, C111725Lp c111725Lp, String str, String str2, int i, long j) {
        this.A02.incrementAndGet();
    }

    @Override // p000X.C4JI
    public void C8t(CallerContext callerContext, C111725Lp c111725Lp, String str, String str2, int i, long j, long j2) {
        if (j == -1 || j2 == -1) {
            return;
        }
        A00(j, j2);
    }
}
