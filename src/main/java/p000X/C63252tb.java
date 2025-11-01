package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63252tb implements InterfaceC13200bS {

    /* renamed from: $t */
    public final int f224$t;
    public final Object A00;

    public C63252tb(Object obj, int i) {
        this.f224$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        C55402dl c55402dl;
        if (this.f224$t != 0) {
            C1EB.A00((C1EB) this.A00, null);
            return;
        }
        C1BN.A0B();
        C33971d8 c33971d8 = (C33971d8) this.A00;
        synchronized (c33971d8) {
            if (C33971d8.A07(c33971d8) && (c55402dl = c33971d8.A01) != null) {
                synchronized (c55402dl) {
                    ScheduledFuture scheduledFuture = c55402dl.A03;
                    if (scheduledFuture != null && !scheduledFuture.isCancelled() && !c55402dl.A03.isDone()) {
                        c55402dl.A03.cancel(false);
                        c55402dl.A03 = null;
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        C55402dl c55402dl;
        if (this.f224$t != 0) {
            C1EB.A00((C1EB) this.A00, null);
            return;
        }
        C1BN.A0B();
        C33971d8 c33971d8 = (C33971d8) this.A00;
        synchronized (c33971d8) {
            if (C33971d8.A07(c33971d8) && (c55402dl = c33971d8.A01) != null) {
                synchronized (c55402dl) {
                    C18960nH.A0C(C55402dl.class, "onUserLeftApp mSweepFuture=%s", c55402dl.A03);
                    if (c55402dl.A03 == null) {
                        C18960nH.A0C(C55402dl.class, "Scheduling memory leak check in %d ms ", Long.valueOf(c55402dl.A04 ? 500L : LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
                        c55402dl.A03 = c55402dl.A06.schedule(c55402dl.A05, c55402dl.A04 ? 500L : LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }
    }
}
