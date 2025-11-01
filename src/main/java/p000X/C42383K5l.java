package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.K5l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42383K5l implements InterfaceC163517ka {
    public Integer A00;
    public ScheduledFuture A01;
    public volatile boolean A0B;
    public final C273418w A09 = C273318u.A00(65552);
    public final C273418w A04 = AbstractC93734aB.A0X();
    public final C273418w A06 = C273318u.A00(131137);
    public final C273418w A07 = C273318u.A00(16396);
    public final C273418w A02 = C273518x.A00(16431);
    public final C273418w A05 = C273518x.A00(16795);
    public final C273418w A08 = C273318u.A00(114738);
    public final C273418w A03 = C273318u.A00(114756);
    public final Map A0A = C18N.A10();

    @Override // p000X.InterfaceC163517ka
    public void BpK() {
        this.A0B = false;
        ScheduledFuture scheduledFuture = this.A01;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A01 = null;
    }

    @Override // p000X.InterfaceC163517ka
    public void BpM() {
        C0M4 c0m4 = this.A03.A00;
        if (((C104964wA) c0m4.get()).A01() && ((Random) C273418w.A0D(this.A06)).nextInt((int) ((C104964wA) c0m4.get()).A00()) == 0) {
            this.A0B = true;
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A09);
            c0m4.get();
            C1BN.A0A();
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = null;
            if (C18N.A0B(C1CO.A08(), 36603648326835107L) > 0) {
                c0m4.get();
                C1BN.A0A();
                if (C18N.A0B(C1CO.A08(), 36603648326900644L) > 0) {
                    AbstractC28731Ga.A00 = true;
                    ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A02);
                    KQH kqh = new KQH();
                    kqh.A00 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0m4.get();
                    C1BN.A0A();
                    long jA0B = C18N.A0B(C1CO.A08(), 36603648326835107L);
                    c0m4.get();
                    C1BN.A0A();
                    scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceA0z.scheduleWithFixedDelay(kqh, jA0B, C18N.A0B(C1CO.A08(), 36603648326900644L), TimeUnit.SECONDS);
                }
            }
            this.A01 = scheduledFutureScheduleWithFixedDelay;
        }
    }
}
