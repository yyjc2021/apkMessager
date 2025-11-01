package p000X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105924yP {
    public InterfaceC163467kV A00;
    public InterfaceC161977hz A01;
    public ScheduledExecutorService A02;
    public ScheduledFuture A03;

    public synchronized void A00(final C105894yM c105894yM) {
        long j = c105894yM.A00;
        ScheduledFuture scheduledFuture = this.A03;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A03 = this.A02.scheduleWithFixedDelay(new Runnable(c105894yM, this) { // from class: X.4yQ
            public static final String __redex_internal_original_name = "CpuSpinScheduler$1";
            public boolean A00 = true;
            public final C105894yM A01;
            public final /* synthetic */ C105894yM A02;
            public final /* synthetic */ C105924yP A03;

            {
                this.A03 = this;
                this.A02 = c105894yM;
                this.A01 = c105894yM;
            }

            @Override // java.lang.Runnable
            public void run() {
                C105924yP c105924yP = this.A03;
                boolean z = this.A00;
                C105894yM c105894yM2 = this.A01;
                String str = c105894yM2.A03;
                if (z) {
                    c105924yP.A00.D5U(str, c105894yM2.A01, c105894yM2.A02);
                }
                try {
                    C7TD c7tdAO8 = c105924yP.A00.AO8();
                    if (c7tdAO8 != null) {
                        c105924yP.A01.CqQ(c105894yM2, c7tdAO8);
                    }
                } catch (C155147Mk e) {
                    AbstractC09940Nm.A00("CpuSpinScheduler", "CPU spin detection failed", e);
                }
                this.A00 = false;
            }
        }, 0L, j, TimeUnit.SECONDS);
    }
}
