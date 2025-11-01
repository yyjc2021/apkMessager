package p000X;

import com.facebook.inject.FbInjector;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: X.LzJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46391LzJ extends LD1 {
    public final C0M4 A02 = C271818c.A00(66011);
    public C0M4 A00 = FbInjector.A00;
    public final C0M4 A03 = C271918d.A00(16396);
    public Semaphore A01 = new Semaphore(0);

    public boolean A04(TimeUnit timeUnit) {
        try {
            if (!this.A01.tryAcquire(1000L, timeUnit)) {
                return false;
            }
            AbstractC93734aB.A0I(this.A03).post(new RunnableC50008O8c(this));
            return true;
        } catch (InterruptedException e) {
            C18960nH.A0I("DelayedLaunchPrivacyFlowTriggerFetcher", "Thread interrupted when it's waiting for PFT response: %s", e);
            return false;
        }
    }
}
