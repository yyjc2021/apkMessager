package p000X;

import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.04n */
/* loaded from: classes.dex */
public final class C060704n implements C0NH {
    public final Executor A03;
    public final Object A00 = new Object();
    public final Random A02 = new Random();
    public final List A01 = new ArrayList();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.04n) */
    public static synchronized void A00(C060704n c060704n, String str, String str2, Throwable th) {
        synchronized (c060704n) {
            if (C22890uC.A01) {
                List<C22920uF> list = c060704n.A01;
                if (!list.isEmpty()) {
                    C18960nH.A0O("lacrima", "Sending pending soft errors... [%d]", Integer.valueOf(list.size()));
                    for (C22920uF c22920uF : list) {
                        synchronized (c060704n.A00) {
                            try {
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (C22890uC.A01) {
                            C22890uC.A00(c22920uF.A00, c22920uF.A01, c22920uF.A02);
                        }
                    }
                }
                synchronized (c060704n.A00) {
                    try {
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (C22890uC.A01) {
                    C22890uC.A00(str, str2, th);
                }
            } else {
                List list2 = c060704n.A01;
                if (list2.size() < 100) {
                    C18960nH.A0O("lacrima", "Soft error detector missing: %s %s, delaying", str, str2);
                    C22920uF c22920uF2 = new C22920uF();
                    c22920uF2.A00 = str;
                    c22920uF2.A01 = str2;
                    c22920uF2.A02 = th;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list2.add(c22920uF2);
                } else {
                    C18960nH.A0O("lacrima", "Soft error detector missing: %s %s, skipping", str, str2);
                }
            }
        }
    }

    @Override // p000X.C0NH
    public void CqM(EnumC16870jG enumC16870jG, String str, String str2) {
        CqN(enumC16870jG, str, str2, null);
    }

    @Override // p000X.C0NH
    public void DBL(String str, Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "Empty cause message";
        }
        DBK(str, message, th, 1);
    }

    @Override // p000X.C0NH
    public void Ck2() {
        throw AnonymousClass001.A0q("Not supported");
    }

    @Override // p000X.C0NH
    public void CkA() {
        throw AnonymousClass001.A0q("Not supported");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000a  */
    @Override // p000X.C0NH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CqN(EnumC16870jG enumC16870jG, String str, String str2, Throwable th) {
        int i;
        if (enumC16870jG != EnumC16870jG.LEGACY_FAIL_HARDER) {
            EnumC16870jG enumC16870jG2 = EnumC16870jG.FAIL_FUNCTIONAL;
            i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            if (enumC16870jG == enumC16870jG2) {
                i = 1;
            }
        }
        DBK(AbstractC10760Rg.A0x("IMPACT_", enumC16870jG.name(), "::", str), str2, th, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x003a  */
    @Override // p000X.C0NH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cqp(Throwable th) {
        final C059503r c059503r = C059503r.A07;
        if (c059503r == null) {
            if (AbstractC20300pb.A00 != 4) {
                A00(this, "javascript", "JavascriptCrashDetector not initialized", th);
                return;
            }
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (c059503r.A06) {
            String message = th.getMessage();
            if (message == null) {
                message = "javascript";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            C059403q c059403q = c059503r.A02;
            Map map = c059403q.A06;
            Long l = (Long) map.get(message);
            if (l != null) {
                boolean z = System.currentTimeMillis() - l.longValue() < c059403q.A03;
                if (!z) {
                    Map map2 = c059403q.A04;
                    Long l2 = (Long) map2.get(message);
                    long jLongValue = l2 == null ? 0L : l2.longValue();
                    long j = c059403q.A02;
                    if (jLongValue % Math.min(1000L, j) != 0) {
                        z = true;
                    } else {
                        Long l3 = (Long) c059403q.A07.get(message);
                        if ((l3 == null ? 0L : l3.longValue()) >= c059403q.A01) {
                            Long l4 = (Long) map2.get(message);
                            if ((l4 == null ? 0L : l4.longValue()) % Math.min(c059403q.A00, j) != 0) {
                            }
                        }
                    }
                }
                if (map.size() > 1000) {
                    map.clear();
                    c059403q.A05.clear();
                    c059403q.A08.clear();
                    c059403q.A04.clear();
                    c059403q.A07.clear();
                }
                if (z) {
                    Map map3 = c059403q.A08;
                    Long l5 = (Long) map3.get(message);
                    AnonymousClass001.A1B(message, (l5 == null ? 0L : l5.longValue()) + 1, map3);
                    Map map4 = c059403q.A04;
                    Long l6 = (Long) map4.get(message);
                    AnonymousClass001.A1B(message, (l6 == null ? 0L : l6.longValue()) + 1, map4);
                } else {
                    Map map5 = c059403q.A05;
                    Map map6 = c059403q.A08;
                    Long l7 = (Long) map6.get(message);
                    AnonymousClass001.A1B(message, (l7 == null ? 0L : l7.longValue()) + 1, map5);
                    AnonymousClass001.A1B(message, 0L, map6);
                    AnonymousClass001.A1B(message, 1L, c059403q.A04);
                    AnonymousClass001.A1B(message, System.currentTimeMillis(), map);
                    Map map7 = c059403q.A07;
                    Long l8 = (Long) map7.get(message);
                    AnonymousClass001.A1B(message, (l8 == null ? 0L : l8.longValue()) + 1, map7);
                    C0v3 c0v3 = c059503r.A04;
                    c0v3.A01();
                    final C19700oY c19700oY = new C19700oY(th);
                    c19700oY.A0A(AbstractC19630oQ.A5J, "javascript");
                    C19610oM c19610oM = AbstractC19630oQ.A3P;
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    c19700oY.A09(c19610oM, lValueOf);
                    c19700oY.A09(AbstractC19630oQ.A1g, lValueOf);
                    C19610oM c19610oM2 = AbstractC19630oQ.A1h;
                    Long l9 = (Long) map5.get(message);
                    C19700oY.A02(c19610oM2, c19700oY, l9 == null ? 0L : l9.longValue());
                    C19700oY.A02(AbstractC19630oQ.A2m, c19700oY, SystemClock.uptimeMillis() - c0v3.A02);
                    C22690tn.A00(c19700oY, threadCurrentThread, th);
                    c19700oY.A07(AbstractC19630oQ.A0R, true);
                    final C19740oc c19740oc = c059503r.A01;
                    final int i = c059503r.A00;
                    if (c19740oc.A08) {
                        C20570q8.A05.execute(new Runnable() { // from class: X.0oZ
                            public static final String __redex_internal_original_name = "CollectorManager$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                C19740oc c19740oc2 = c19740oc;
                                InterfaceC21340rU interfaceC21340rU = c059503r;
                                C19700oY c19700oY2 = c19700oY;
                                int i2 = i;
                                EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
                                c19740oc2.A0E(enumC20320pd, interfaceC21340rU);
                                EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
                                C22370tF limiter = interfaceC21340rU.getLimiter();
                                C19740oc.A03(c19700oY2, c19740oc2, enumC20320pd2, interfaceC21340rU, limiter, null, i2);
                                C19740oc.A03(c19700oY2, c19740oc2, enumC20320pd, interfaceC21340rU, limiter, null, i2);
                                c19740oc2.A0D(enumC20320pd, interfaceC21340rU);
                            }
                        });
                    } else {
                        EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
                        c19740oc.A0E(enumC20320pd, c059503r);
                        C19740oc.A03(c19700oY, c19740oc, EnumC20320pd.CRITICAL_REPORT, c059503r, null, null, i);
                        C19740oc.A03(c19700oY, c19740oc, enumC20320pd, c059503r, null, null, i);
                        c19740oc.A0D(enumC20320pd, c059503r);
                    }
                    c059503r.A00++;
                }
            }
        }
    }

    @Override // p000X.C0NH
    public void DBH(final C09D c09d) {
        if (this.A02.nextInt(Math.max(1, c09d.A00)) == 0) {
            C0Lj c0Lj = c09d.A01;
            final Throwable c16890jI = c0Lj.get() == null ? new C16890jI(AbstractC10760Rg.A0k(c09d.A02, " | ", c09d.A03), null) : (Throwable) c0Lj.get();
            if (AbstractC20300pb.A00 != 4) {
                this.A03.execute(new Runnable() { // from class: X.0uD
                    public static final String __redex_internal_original_name = "LacrimaSoftErrorImpl$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C060704n c060704n = this;
                        C09D c09d2 = c09d;
                        C060704n.A00(c060704n, c09d2.A02, c09d2.A03, c16890jI);
                    }
                });
            }
        }
    }

    @Override // p000X.C0NH
    public void DBJ(String str, String str2, int i) {
        C09E c09e = new C09E();
        c09e.A02 = str;
        c09e.A03 = str2;
        c09e.A00 = i;
        DBH(new C09D(c09e));
    }

    @Override // p000X.C0NH
    public void DBR(String str, String str2) {
        CqM(EnumC16870jG.LEGACY_FAIL_HARDER, str, str2);
    }

    @Override // p000X.C0NH
    public void DBS(String str, String str2, Throwable th) {
        CqN(EnumC16870jG.LEGACY_FAIL_HARDER, str, str2, th);
    }

    @Override // p000X.C0NH
    public void DBT(String str, Throwable th) {
        CqN(EnumC16870jG.LEGACY_FAIL_HARDER, str, th.getMessage() != null ? th.getMessage() : "", th);
    }

    public C060704n(Executor executor) {
        this.A03 = executor;
    }

    @Override // p000X.C0NH
    public void DBI(String str, String str2) {
        DBH(C09D.A00(str, str2));
    }

    @Override // p000X.C0NH
    public void DBK(String str, String str2, Throwable th, int i) {
        C09E c09eA01 = C09D.A01(str, str2);
        c09eA01.A04 = th;
        c09eA01.A00 = i;
        DBH(new C09D(c09eA01));
    }

    @Override // p000X.C0NH
    public void softReport(String str, String str2, Throwable th) {
        C09E c09eA01 = C09D.A01(str, str2);
        c09eA01.A04 = th;
        DBH(new C09D(c09eA01));
    }

    @Override // p000X.C0NH
    public void DBN(C09D c09d) {
        DBH(c09d);
    }

    @Override // p000X.C0NH
    public void softReport(String str, Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "Empty cause message";
        }
        softReport(str, message, th);
    }
}
