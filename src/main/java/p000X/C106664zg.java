package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.fbservice.service.BlueServiceLogic;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stickers.service.StickersQueue;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Iterator;

/* renamed from: X.4zg */
/* loaded from: classes4.dex */
public final class C106664zg implements InterfaceC93454Zf, CallerContextable {
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final ImmutableSet A0A;
    public static final C106134yn A0B;
    public static final String __redex_internal_original_name = "StickersAssetsDownloadConditionalWorkerInfo";
    public final C273418w A01 = C273518x.A00(16478);
    public final C273418w A05 = C273518x.A00(131160);
    public final C273418w A02 = C273518x.A00(16809);
    public final C273418w A03 = C273518x.A00(65663);
    public final InterfaceC12750aj A06 = new InterfaceC12750aj() { // from class: X.4zj
        @Override // p000X.InterfaceC12750aj
        public /* bridge */ /* synthetic */ Object get() {
            return AbstractC93754aD.A0l(131875);
        }
    };
    public final C273418w A04 = C273318u.A00(131139);
    public final C106694zk A00 = new C106694zk(A00(), 20, 60000);

    static {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        A0B = c106094yj.A01();
        A0A = new SingletonImmutableSet(StickersQueue.class);
        C28051Cd c28051Cd = AbstractC106674zi.A00;
        C4JC c4jcA06 = c28051Cd.A06("last_partial_download_time");
        C24750yX.A0C(c4jcA06);
        A09 = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("last_wifi_connection");
        C24750yX.A0C(c4jcA062);
        A08 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("download_complete_time");
        C24750yX.A0C(c4jcA063);
        A07 = (C28051Cd) c4jcA063;
    }

    private final InterfaceC17960lN A00() {
        return (InterfaceC17960lN) this.A05.A00.get();
    }

    private final boolean A01(boolean z) {
        if (!((DeviceConditionHelper) C273418w.A0D(this.A02)).A02(false)) {
            if (z) {
                C0M4 c0m4 = this.A03.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = A08;
                if (!fbSharedPreferencesA0R.BRj(c28051Cd)) {
                    AbstractC93754aD.A1A(A00(), C18P.A0U(c0m4), c28051Cd);
                }
            }
            long jAxM = C273418w.A0B(this.A03).AxM(A08, A00().now());
            long jNow = A00().now();
            C273418w.A0G(this.A04);
            if (jNow < jAxM + 86400000) {
                return true;
            }
        }
        if (!z) {
            return false;
        }
        AbstractC93754aD.A1A(A00(), C273418w.A0A(this.A03), A08);
        return false;
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC93454Zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long AuI(FbUserSession fbUserSession) {
        long jAxM;
        long jNow;
        long j;
        if (!((Boolean) AbstractC272018e.A05(66279)).booleanValue()) {
            return 604800000L;
        }
        if (((AnonymousClass516) this.A04.A00.get()).A00()) {
            jAxM = A00().now();
        } else {
            C0M4 c0m4 = this.A03.A00;
            jAxM = C18N.A0R(c0m4).AxM(A07, 0L);
            if (jAxM == 0) {
                jAxM = C18N.A0R(c0m4).AxM(A09, 0L);
                if (A01(false)) {
                    jNow = Math.max(A00().now() + 3600000, jAxM + 1800000);
                } else if (jAxM != 0) {
                    j = 1800000;
                } else {
                    jNow = A00().now();
                }
                if (jNow != -1) {
                    return Math.max(jNow - A00().now(), 60000L);
                }
                return 604800000L;
            }
            jNow = jAxM + j;
            if (jNow != -1) {
            }
        }
        j = 86400000;
        jNow = jAxM + j;
        if (jNow != -1) {
        }
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return AbstractC93734aB.A0P(313698419837672L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        return A0B;
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4 A[RETURN] */
    @Override // p000X.InterfaceC93454Zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D7l(FbUserSession fbUserSession) {
        boolean zA1O;
        C24750yX.A0G(fbUserSession, 0);
        ImmutableSet immutableSet = A0A;
        if (!immutableSet.isEmpty()) {
            Iterator<E> it = immutableSet.iterator();
            while (it.hasNext()) {
                if (!((BlueServiceLogic) C273418w.A0D(this.A01)).A03((Class) it.next())) {
                    break;
                }
            }
            if (!((AnonymousClass516) C273418w.A0D(this.A04)).A00() && this.A00.A00() && C18P.A1P(66279) && !C18P.A1P(101197)) {
                C0M4 c0m4 = this.A03.A00;
                long jAxM = C18N.A0R(c0m4).AxM(A07, 0L);
                zA1O = AnonymousClass001.A1O((jAxM > 0L ? 1 : (jAxM == 0L ? 0 : -1)));
                boolean zA1T = C18O.A1T((A00().now() > (jAxM + 86400000) ? 1 : (A00().now() == (jAxM + 86400000) ? 0 : -1)));
                if (!zA1O) {
                    if (A00().now() < C18N.A0R(c0m4).AxM(A09, 0L) + 1800000) {
                        return false;
                    }
                } else if (!zA1T) {
                    return false;
                }
                if (!(!A01(true))) {
                    return true;
                }
            }
        } else if (!((AnonymousClass516) C273418w.A0D(this.A04)).A00()) {
            C0M4 c0m42 = this.A03.A00;
            long jAxM2 = C18N.A0R(c0m42).AxM(A07, 0L);
            zA1O = AnonymousClass001.A1O((jAxM2 > 0L ? 1 : (jAxM2 == 0L ? 0 : -1)));
            boolean zA1T2 = C18O.A1T((A00().now() > (jAxM2 + 86400000) ? 1 : (A00().now() == (jAxM2 + 86400000) ? 0 : -1)));
            if (!zA1O) {
            }
            if (!(!A01(true))) {
                break;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}
