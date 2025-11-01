package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TLE {
    public C57223Sj9 A00;
    public boolean A01;
    public boolean A02;
    public final C273418w A05 = C18N.A0L();
    public final C273418w A04 = AbstractC165607oQ.A0O();
    public final C273418w A03 = C273318u.A00(16417);
    public final Runnable A06 = new RunnableC59744Twf(this);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.TLE) */
    public static final synchronized boolean A00(FbUserSession fbUserSession, TLE tle) {
        synchronized (tle) {
            C02M.A05("MessagingInBlueInteractionStore.hasInitiated", 941761655);
            try {
                if (tle.A02) {
                    C02M.A00(432675963);
                    return true;
                }
                tle.A02 = true;
                C02M.A05("MessagingInBlueInteractionStore.createStoreData", 562648701);
                try {
                    C273418w c273418w = tle.A05;
                    C056602h c056602h = new C056602h(new EGU(fbUserSession, 32));
                    C056602h c056602h2 = new C056602h(new EGU(tle, 33));
                    C57223Sj9 c57223Sj9 = new C57223Sj9();
                    c57223Sj9.A02 = c273418w;
                    c57223Sj9.A01 = c056602h;
                    c57223Sj9.A00 = c056602h2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C02M.A00(1605167247);
                    try {
                        C02M.A05("MessagingInBlueInteractionStore.initStoreData", 1457139336);
                        try {
                            tle.A00 = c57223Sj9;
                            C02M.A00(30265425);
                            ((ScheduledExecutorService) C273418w.A0D(tle.A03)).execute(new RunnableC59743Twe(tle));
                            C02M.A00(-542177800);
                            return false;
                        } catch (Throwable th) {
                            C02M.A00(1158646265);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Throwable th3) {
                    C02M.A00(-994404806);
                    throw th3;
                }
            } catch (Throwable th4) {
                C02M.A00(-1969424185);
                throw th4;
            }
        }
    }
}
