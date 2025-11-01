package p000X;

import android.os.SystemClock;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.0tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC22400tI {
    public static long A00 = -2;
    public static long A01 = -2;
    public static long A02 = -2;
    public static long A03 = -2;
    public static boolean A04;
    public static boolean A05;
    public static final C09990Nr A06 = C09990Nr.A00("ActivityThreadDataCollector");

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(final InterfaceC20290pa interfaceC20290pa, final C0v3 c0v3, int i, boolean z) throws ClassNotFoundException {
        C15530fR c15530fR;
        C09990Nr c09990Nr;
        Object[] objArr;
        String str;
        if (A05) {
            return;
        }
        C09990Nr c09990Nr2 = A06;
        boolean z2 = false;
        if (C15530fR.A09) {
            c15530fR = C15530fR.A07;
        } else {
            C17140ji c17140jiA01 = C17140ji.A01(i, z);
            AnonymousClass066.A00(c17140jiA01);
            C15620fd c15620fdA00 = C15620fd.A00(c17140jiA01);
            C15720fn c15720fnA00 = C15720fn.A00(c17140jiA01);
            synchronized (C15530fR.A0C) {
                if (!C15530fR.A09) {
                    C15650fg c15650fgA00 = C15650fg.A00(c17140jiA01);
                    if (!(c15720fnA00 != null) || c15650fgA00 == null || c15620fdA00 == null) {
                        C15530fR.A08 = true;
                    } else {
                        C15530fR.A08 = false;
                        C15530fR c15530fR2 = new C15530fR();
                        c15530fR2.A06 = c17140jiA01;
                        c15530fR2.A02 = c15650fgA00;
                        c15530fR2.A01 = c15620fdA00;
                        c15530fR2.A03 = c15720fnA00;
                        C15790fu c15790fu = new C15790fu();
                        c15790fu.A01 = c17140jiA01;
                        c15790fu.A00 = c15620fdA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c15530fR2.A04 = c15790fu;
                        c15530fR2.A00 = new C15520fQ(c15530fR2);
                        C15910g9 c15910g9 = new C15910g9(c15620fdA00, c15720fnA00, c15790fu, c17140jiA01, "AppThread Handler What Codes");
                        c15910g9.A00 = c15530fR2;
                        c15910g9.A01 = c15720fnA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c15530fR2.A05 = c15910g9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C15530fR.A07 = c15530fR2;
                    }
                    C15530fR.A09 = true;
                }
                c15530fR = C15530fR.A07;
            }
        }
        if (c15530fR == null) {
            C09990Nr.A02(c09990Nr2, "Cannot create an instance of ActivityLifecycleHook");
        } else {
            EnumC15550fT enumC15550fT = EnumC15550fT.A05;
            InterfaceC15540fS interfaceC15540fS = new InterfaceC15540fS() { // from class: X.0tH
                /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
                @Override // p000X.InterfaceC15540fS
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BsX(AbstractC15740fp abstractC15740fp) throws Throwable {
                    C09990Nr c09990Nr3;
                    Long lValueOf;
                    Long lValueOf2;
                    C15770fs c15770fs;
                    boolean z3;
                    long j;
                    long j2;
                    long j3;
                    long j4;
                    InterfaceC20290pa interfaceC20290pa2 = interfaceC20290pa;
                    C0v3 c0v32 = c0v3;
                    boolean z4 = true;
                    if (!AbstractC22400tI.A05) {
                        AbstractC22400tI.A06.A08("We received a hooked handler on pause call when we are not supposed to be hooked. Marking it on.\n Info: %s", abstractC15740fp);
                        AbstractC22400tI.A05 = true;
                    }
                    EnumC15550fT enumC15550fT2 = EnumC15550fT.A05;
                    EnumC15550fT enumC15550fT3 = abstractC15740fp.A0D;
                    if (!AnonymousClass001.A1N(enumC15550fT2.equals(enumC15550fT3) ? 1 : 0)) {
                        AbstractC22400tI.A06.A08("Got handler info from the wrong Activity lifecycle state %s (expected on pause). \n\t State: %s \n\t \n\t Info: %s", enumC15550fT3.friendlyName, enumC15550fT3, abstractC15740fp);
                        return;
                    }
                    boolean z5 = AbstractC22400tI.A04;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (z5) {
                        try {
                            try {
                                c09990Nr3 = AbstractC22400tI.A06;
                                lValueOf = Long.valueOf(jUptimeMillis);
                                lValueOf2 = Long.valueOf(jCurrentTimeMillis);
                                c15770fs = (C15770fs) abstractC15740fp;
                                c15770fs.A02();
                                z3 = c15770fs.A03;
                                j = AbstractC22400tI.A01;
                                j2 = AbstractC22400tI.A00;
                                AbstractC22400tI.A01 = -2L;
                                AbstractC22400tI.A00 = -2L;
                                j3 = AbstractC22400tI.A03;
                                j4 = AbstractC22400tI.A02;
                            } catch (C15930gB | ClassCastException e) {
                                e = e;
                                z4 = false;
                            }
                            if (j3 == -6 && j4 == -6 && j > 0 && j2 > 0) {
                                try {
                                    try {
                                        interfaceC20290pa2.CJO(c15770fs);
                                        c0v32.A01().A0A(jUptimeMillis, jCurrentTimeMillis, z3);
                                        AbstractC22400tI.A03 = jUptimeMillis;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (!z4) {
                                            jUptimeMillis = -2;
                                        }
                                        AbstractC22400tI.A03 = jUptimeMillis;
                                        if (!z4) {
                                        }
                                        AbstractC22400tI.A02 = jCurrentTimeMillis;
                                        throw th;
                                    }
                                } catch (C15930gB | ClassCastException e2) {
                                    e = e2;
                                    AbstractC23000uN.A00().C3q("ActThreadDataOnCall", e, null);
                                    AbstractC22400tI.A01(e, "Failed to parse handler info given to on pause. Info: %s", abstractC15740fp);
                                    if (!z4) {
                                        jUptimeMillis = -2;
                                    }
                                    AbstractC22400tI.A03 = jUptimeMillis;
                                    if (!z4) {
                                        jCurrentTimeMillis = -2;
                                    }
                                    AbstractC22400tI.A02 = jCurrentTimeMillis;
                                    return;
                                }
                                AbstractC22400tI.A02 = jCurrentTimeMillis;
                                return;
                            }
                            c09990Nr3.A08("We received an unexpected on pause (info type:  %s) handler callback.\n\tGot current handler hook rel time as %d ms%s and previous rel binder hook time of %s ms.\n\tGot current handler hook abs time as %d ms%s and previous abs binder hook time of %s ms\n Info: %s", c15770fs.A0D.friendlyName, lValueOf, j3 != -6 ? ", but should be waiting" : "", j > 0 ? Long.toString(j) : "<not set>", lValueOf2, j4 == -6 ? "" : ", but should be waiting", j2 > 0 ? Long.toString(j2) : "<not set>", c15770fs);
                        } catch (Throwable th2) {
                            th = th2;
                            z4 = false;
                            jUptimeMillis = -2;
                            AbstractC22400tI.A03 = jUptimeMillis;
                            if (!z4) {
                                jCurrentTimeMillis = -2;
                            }
                            AbstractC22400tI.A02 = jCurrentTimeMillis;
                            throw th;
                        }
                    }
                    AbstractC22400tI.A03 = -2L;
                    AbstractC22400tI.A02 = -2L;
                }
            };
            if (C15530fR.A09) {
                boolean z3 = C15530fR.A08 ? false : true;
                AnonymousClass066.A07(z3, "Must init ActivityLifecycleHooker first");
                C15920gA c15920gA = enumC15550fT.activityThreadHandlerWhatCodes;
                if (!(c15920gA.A04.length > 0)) {
                    c09990Nr = C15530fR.A0B;
                    objArr = new Object[]{enumC15550fT};
                    str = "Currently do not know how to hook the specific lifecycle state %s";
                } else if (c15530fR.A05.A03(c15920gA, interfaceC15540fS, enumC15550fT)) {
                    z2 = true;
                    AbstractC17840l7.A01(z2, 1);
                } else {
                    c09990Nr = C15530fR.A0B;
                    objArr = new Object[]{enumC15550fT};
                    str = "Could not add the ActivityThread handler hook for %s";
                }
                c09990Nr.A08(str, objArr);
                AbstractC17840l7.A01(z2, 1);
            }
        }
        A05 = z2;
        C0Ns c0Ns = C15530fR.A0A;
        C20430po c20430poA01 = c0v3.A01();
        String string = c0Ns.A00;
        if (string == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            C0Ns.A01(c0Ns, sbA0k);
            string = sbA0k.toString();
            c0Ns.A00 = string;
        }
        C20430po.A04(c20430poA01, string, 493, 494, z2);
    }

    public static void A01(Throwable th, String str, Object... objArr) throws ClassNotFoundException {
        Random random = C0l6.A00;
        if (random == null) {
            random = new Random(System.currentTimeMillis() ^ AnonymousClass001.A0S().hashCode());
            C0l6.A00 = random;
        }
        if (random.nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) != 1) {
            C09990Nr.A03(A06.A01, str, th, objArr, 6, 2);
            return;
        }
        String str2 = String.format(str, objArr);
        A06.A0A(th, "Sending Direct SoftErrorReport for errmsg: %s", str2);
        DirectReports.A02(null, null, null, null, "android_reliability_on_pause_hooking", str2, th);
    }
}
