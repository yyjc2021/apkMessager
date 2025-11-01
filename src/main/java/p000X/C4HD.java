package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4HD */
/* loaded from: classes3.dex */
public final class C4HD {
    public int A00;
    public long A01;
    public long A02;
    public Context A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public boolean A08;

    public static final UserFlowLogger A00(C4HD c4hd) {
        return (UserFlowLogger) c4hd.A07.A00.get();
    }

    public static final void A01(C4HD c4hd) {
        if (c4hd.A08) {
            C57342hY c57342hY = C57322hW.A00(c4hd.A03, c4hd.A04).A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c57342hY.A02;
            c1ye.A05(C18M.A00(95), "cleanUpNotificationE2eTraceLog");
            try {
                if (C57342hY.A00(c57342hY)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04(C18M.A00(96), "cleanUpNotificationE2eTraceLog");
                    try {
                        try {
                            SecureMessageOverWAPushNotificationHandlerImplementation.A02(new C22443Alj(c57342hY.A00, 33));
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
                c1ye.A00();
                A00(c4hd).flowEndSuccess(c4hd.A01);
                c4hd.A08 = false;
                c4hd.A00 = -1;
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        }
    }

    public final boolean A02() {
        this.A05.A00.get();
        C24750yX.A0G(this.A04, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159238329674693L);
    }

    public final boolean A03(boolean z) {
        int i = 0;
        long j = this.A02;
        UserFlowLogger userFlowLoggerA00 = A00(this);
        long j2 = this.A01;
        UserFlowConfig userFlowConfig = new UserFlowConfig("notification_e2e_notification_level", false);
        userFlowConfig.mTtlMs = j;
        boolean zFlowStartIfNotOngoing = userFlowLoggerA00.flowStartIfNotOngoing(j2, userFlowConfig);
        if (zFlowStartIfNotOngoing) {
            this.A00 = i;
        } else if (z) {
            i = this.A00 + 1;
            this.A00 = i;
        }
        if (!this.A08) {
            this.A08 = true;
            AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.4Xh
                public static final String __redex_internal_original_name = "SecureMessageOverWANotificationsE2ENotificationLevelLogger$maybeStartTimerToEndFlow$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C4HD.A01(this.A00);
                }
            }, this.A02);
        }
        return zFlowStartIfNotOngoing;
    }
}
