package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1Si */
/* loaded from: classes2.dex */
public final class C31331Si {
    public Long A00;
    public Runnable A01;
    public String A02;
    public boolean A03;
    public final C0Js A04;
    public final C31371Sm A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0H;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final Context A0L;
    public final C0M4 A0M;
    public final Set A0O;
    public final C0M4 A0E = new C271818c(16812);
    public final C0M4 A0F = new C271818c(16813);
    public final C0M4 A0N = new C271818c(49154);
    public final C0M4 A0G = new C271818c(16658);
    public final C0M4 A09 = new C271818c(131160);
    public final C0M4 A0I = new C271918d(16425);

    public C31331Si() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0L = contextA00;
        this.A0J = new C27801Bb(contextA00, 131204);
        this.A0B = new C271818c(16809);
        this.A0M = new C271818c(16721);
        this.A08 = new C271818c(65725);
        this.A0A = new C271818c(16795);
        this.A0C = new C271818c(67713);
        this.A07 = new C271818c(49503);
        this.A0K = new C271818c(16523);
        this.A0D = new C271818c(16518);
        this.A05 = C31371Sm.A00;
        this.A04 = (C0Js) C272118f.A01(65750);
        this.A0O = new HashSet();
        this.A06 = new C271818c(16526);
        this.A0H = new C271818c(67293);
        this.A03 = true;
        this.A01 = null;
        this.A00 = null;
        this.A02 = null;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.1Si) */
    public static synchronized String A00(C31331Si c31331Si, FbUserSession fbUserSession) {
        String strA0A;
        synchronized (c31331Si) {
            strA0A = ((C55592e6) C1C7.A04(fbUserSession, 65831)).A0A();
        }
        return strA0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(boolean z) {
        boolean z2;
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326202029464562L);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326202029530099L)) {
            z2 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342088376983780L);
        }
        return z ? zAc4 : zAc4 || z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00f0 A[Catch: all -> 0x0137, TryCatch #1 {all -> 0x0137, blocks: (B:84:0x0057, B:86:0x005b, B:88:0x007a, B:89:0x0083, B:91:0x00b1, B:92:0x00c0, B:94:0x00c4, B:98:0x00da, B:104:0x00fb, B:103:0x00f0), top: B:125:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Activity activity, FbUserSession fbUserSession) {
        int i;
        int i2;
        C02M.A05("NavigationLoggerActivityCore.activityResumed", -1597974925);
        try {
            synchronized (AbstractC55552e2.A00) {
                if ((activity instanceof InterfaceC55562e3) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316559827807459L)) {
                    i2 = -237036030;
                } else {
                    if (activity != null) {
                        this.A0O.add(activity);
                    }
                    C02M.A05("NavigationLoggerActivityCore.resetSendToBackgroundDetectors", -1959232478);
                    try {
                        if (this.A01 != null) {
                            ((C4C8) this.A0I.get()).CoO(this.A01);
                            this.A01 = null;
                        }
                        C02M.A00(-1233834110);
                        C02M.A05("NavigationLoggerActivityCore.checkAppBroughtToForeground", -2003487608);
                        try {
                            if (this.A03) {
                                this.A03 = false;
                                this.A0E.get();
                                RealtimeSinceBootClock.A00.now();
                                C0M4 c0m4 = this.A0F;
                                if (((C55582e5) c0m4.get()).A00.A00() == null) {
                                    ((C55582e5) c0m4.get()).A00(fbUserSession, "foreground");
                                }
                                C0M4 c0m42 = this.A0G;
                                ((C35221fa) c0m42.get()).A08("click_point", "foreground");
                                this.A0H.get();
                                if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131089).A00.get())).Ac4(72342088376721634L)) {
                                    ((C35221fa) c0m42.get()).A08("is_first_foreground_navigation", AnonymousClass001.A0K());
                                }
                                Long l = AbstractC07660Bt.A01;
                                if (l != null) {
                                    AbstractC07660Bt.A01 = null;
                                    boolean z = SystemClock.elapsedRealtime() - l.longValue() <= 500;
                                    if (activity != null) {
                                        boolean z2 = activity.getClass().getName().equals(AbstractC07660Bt.A02);
                                        if (!z || !z2) {
                                            ((C4L1) this.A0K.get()).A02();
                                        }
                                        this.A02 = C1MS.A00((C4L1) this.A0K.get(), ((C47l) this.A06.get()).ALo()).A01();
                                        ((C4C8) this.A0I.get()).Chn(new Runnable() { // from class: X.2eB
                                            public static final String __redex_internal_original_name = "NavigationLoggerActivityCore$2";
                                            public final /* synthetic */ Activity A00;
                                            public final /* synthetic */ C31331Si A01;
                                            public final /* synthetic */ FbUserSession A02;

                                            public RunnableC55622eB(Activity activity2, C31331Si this, FbUserSession fbUserSession2) {
                                                c31331Si = this;
                                                fbUserSession = fbUserSession2;
                                                activity = activity2;
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:90:0x00a2  */
                                            @Override // java.lang.Runnable
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public void run() {
                                                boolean z3;
                                                C31331Si c31331Si = c31331Si;
                                                FbUserSession fbUserSession2 = fbUserSession;
                                                boolean zA01 = C31331Si.A01(true);
                                                Integer num = C0RG.A01;
                                                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c31331Si.A0D.get()), zA01 ? C1OD.A03 : C1OD.A02, "app_state");
                                                NetworkInfo networkInfoA01 = ((DeviceConditionHelper) c31331Si.A0B.get()).A01();
                                                if (c62112rgA00.isSampled()) {
                                                    c62112rgA00.A7f("state", AbstractC56312fJ.A00(num));
                                                    c62112rgA00.A7f("visitation_id", ((C1PD) c31331Si.A0C.get()).A03());
                                                    c62112rgA00.A7f("connection", networkInfoA01 != null ? networkInfoA01.getTypeName() : StrictModeDI.empty);
                                                    c62112rgA00.A7f("nav_attribution_id_json", "");
                                                    c62112rgA00.A7f("nav_attribution_id_v2", C31331Si.A00(c31331Si, fbUserSession2));
                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316220551539535L)) {
                                                        c31331Si.A04.now();
                                                        synchronized (c31331Si.A05) {
                                                        }
                                                    }
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319347261652202L)) {
                                                    if (z3) {
                                                        String str = c31331Si.A02;
                                                        if (str != null) {
                                                            c62112rgA00.A7f("start_session_id", str);
                                                        }
                                                        if (activity == null) {
                                                            c62112rgA00.A7f("launch_source", "chat_heads");
                                                        }
                                                        c62112rgA00.Beo();
                                                    }
                                                } else if (z3) {
                                                    if (activity == null) {
                                                    }
                                                    c62112rgA00.Beo();
                                                }
                                                c31331Si.A00 = Long.valueOf(((InterfaceC17960lN) c31331Si.A09.get()).now());
                                                c31331Si.A02 = null;
                                            }
                                        });
                                    }
                                }
                            }
                            C02M.A00(1788107214);
                            i2 = -307634851;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                i = 1508846526;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1137781299;
                    }
                }
            }
            C02M.A00(i2);
        } catch (Throwable th4) {
            C02M.A00(823914169);
            throw th4;
        }
    }

    public void A03(Activity activity, final FbUserSession fbUserSession) {
        synchronized (AbstractC55552e2.A00) {
            if (activity != null) {
                Set set = this.A0O;
                if (set.remove(activity) && set.isEmpty()) {
                }
            }
            long jNow = ((InterfaceC17960lN) this.A09.get()).now();
            if (this.A01 != null) {
                C18960nH.A0G("NavigationLoggerActivityCore", "Previous sendToBackgroundDetector is still alive");
                ((C4C8) this.A0I.get()).CoO(this.A01);
                this.A01 = null;
            }
            C0M4 c0m4 = this.A0N;
            if (!((C94834cI) c0m4.get()).A00) {
                final boolean z = activity == null;
                this.A01 = new Runnable() { // from class: X.4cJ
                    public static final String __redex_internal_original_name = "NavigationLoggerActivityCore$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z2;
                        HashMap map;
                        C31331Si c31331Si = this.A00;
                        FbUserSession fbUserSession2 = fbUserSession;
                        boolean z3 = z;
                        synchronized (AbstractC55552e2.A00) {
                            if (!c31331Si.A03) {
                                c31331Si.A03 = true;
                                c31331Si.A0E.get();
                                RealtimeSinceBootClock.A00.now();
                                Integer num = C0RG.A0C;
                                if (!((PowerManager) c31331Si.A0J.get()).isScreenOn()) {
                                    num = C0RG.A00;
                                }
                                C62112rg c62112rgA0K = AbstractC93734aB.A0K(C31331Si.A01(false) ? C1OD.A03 : C1OD.A02, AbstractC93734aB.A0J(c31331Si.A0D), "app_state");
                                NetworkInfo networkInfoA01 = ((DeviceConditionHelper) c31331Si.A0B.get()).A01();
                                if (c62112rgA0K.isSampled()) {
                                    c62112rgA0K.A7f("state", AbstractC56312fJ.A00(num));
                                    c62112rgA0K.A7f("visitation_id", ((C1PD) c31331Si.A0C.get()).A03());
                                    c62112rgA0K.A7f("connection", networkInfoA01 != null ? networkInfoA01.getTypeName() : StrictModeDI.empty);
                                    c62112rgA0K.A7f(C18M.A00(220), "");
                                    c62112rgA0K.A7f(C18M.A00(221), C31331Si.A00(c31331Si, fbUserSession2));
                                    if (C18N.A1X(C1CO.A08(), 36316220551539535L)) {
                                        double dNow = c31331Si.A04.now() / 1000.0d;
                                        C31371Sm c31371Sm = c31331Si.A05;
                                        synchronized (c31371Sm) {
                                        }
                                        double d = dNow - 0.0d;
                                        if (num == num && d <= 15.0d) {
                                            c62112rgA0K.A5g("incontent_ads_time_since_last_ad", Double.valueOf(d));
                                            synchronized (c31371Sm) {
                                            }
                                            c62112rgA0K.A7f("incontent_ads_last_ad_client_token", null);
                                            synchronized (c31371Sm) {
                                            }
                                            synchronized (c31371Sm) {
                                            }
                                        }
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                C99284kQ c99284kQ = (C99284kQ) c31331Si.A07.get();
                                synchronized (c99284kQ) {
                                    try {
                                        C99284kQ.A01(c99284kQ);
                                        C0M4 c0m42 = c99284kQ.A0A;
                                        map = new HashMap(((C86173zn) c0m42.get()).A00);
                                        ((C86173zn) c0m42.get()).A04();
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (z2) {
                                    c62112rgA0K.A6Z(AbstractC76793hO.A00(366), map);
                                }
                                C0M4 c0m43 = c31331Si.A0F;
                                if (((C55582e5) c0m43.get()).A00.A01 != null && z2) {
                                    try {
                                        c62112rgA0K.A7f("click_point", (String) ((C55582e5) c0m43.get()).A00.A00());
                                        ((C55582e5) c0m43.get()).A00(fbUserSession2, null);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (z3 && z2) {
                                    c62112rgA0K.A7f("launch_source", "chat_heads");
                                }
                                ((C4L1) c31331Si.A0K.get()).A01();
                                if (z2) {
                                    c62112rgA0K.Beo();
                                }
                                c31331Si.A00 = null;
                                if (!AbstractC93734aB.A0O(c31331Si.A08).A0L()) {
                                    C2TX c2tx = (C2TX) c31331Si.A0A.get();
                                    synchronized (c2tx.A05) {
                                        try {
                                            c2tx.A02.clear();
                                        } catch (Throwable th3) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                };
                ((C4C8) this.A0I.get()).Cht(this.A01, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
            String strA00 = activity != null ? ((C24S) this.A0M.get()).A00(activity) : null;
            if (((C94834cI) c0m4.get()).A00) {
                C2R7 c2r7 = new C2R7("session_end");
                c2r7.A0E("pigeon_reserved_keyword_uuid", strA00);
                c2r7.A0F("session_timeout", ConstantsKt.CAMERA_ID_BACK);
                c2r7.A01 = jNow;
                C99284kQ c99284kQ = (C99284kQ) this.A07.get();
                synchronized (c99284kQ) {
                    C99284kQ.A01(c99284kQ);
                    ((C86173zn) c99284kQ.A0A.get()).A05(c2r7);
                    c99284kQ.A03(c2r7);
                }
                ((C94834cI) c0m4.get()).A00 = false;
            }
        }
    }
}
