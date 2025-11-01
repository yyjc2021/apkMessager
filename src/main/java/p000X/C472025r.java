package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.25r */
/* loaded from: classes2.dex */
public final class C472025r {
    public Context A00;
    public C4EB A01;
    public InterfaceC76673fl A02;
    public C4J9 A03;
    public AnonymousClass458 A04;
    public C4F2 A05;
    public boolean A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final AtomicBoolean A0C;
    public final C0K4 A0D;

    public C472025r(C45U c45u) {
        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
        this.A00 = context;
        this.A07 = new C27801Bb(context, 65619);
        this.A09 = new C271918d((InterfaceC76673fl) null, 16687);
        this.A0B = new C271818c(3);
        this.A0A = new C271818c(82431);
        this.A08 = new C271818c(16426);
        this.A0C = new AtomicBoolean(false);
        this.A0D = AnonymousClass016.A00(C0RG.A01, new C62722sg(this, 2));
        this.A02 = c45u.BBz();
    }

    @NeverInline
    private C472325u A00(FbUserSession fbUserSession) throws Throwable {
        AbstractC272018e.A08(null, this.A02, 16732);
        return new C472325u(fbUserSession, this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(FbUserSession fbUserSession, C472025r c472025r, String str) {
        C4F2 c4f2;
        Integer num;
        if (c472025r.A03 == null || (c4f2 = c472025r.A05) == null) {
            return;
        }
        boolean zIsConnected = c4f2.isConnected();
        c472025r.A00(fbUserSession);
        boolean z = true;
        if (C472325u.A00().booleanValue()) {
            if (c472025r.A05.AeM(c472025r.A04(fbUserSession) ? EnumC472825z.A03 : EnumC472825z.A02) == C23M.A02) {
                if (c472025r.A06) {
                    Preconditions.checkNotNull(c472025r.A05);
                    if (!c472025r.A05.BV9()) {
                        C23M c23m = C23M.A03;
                        Preconditions.checkNotNull(c472025r.A05);
                        if (c472025r.A06(fbUserSession) == c23m) {
                        }
                    } else if (c472025r.A06) {
                        Preconditions.checkNotNull(c472025r.A05);
                        if (!c472025r.A05.BV9()) {
                            C23M c23m2 = C23M.A05;
                            Preconditions.checkNotNull(c472025r.A05);
                            if (c472025r.A06(fbUserSession) != c23m2) {
                                C23M c23m3 = C23M.A06;
                                Preconditions.checkNotNull(c472025r.A05);
                                if (c472025r.A06(fbUserSession) == c23m3) {
                                    z = false;
                                }
                            }
                        }
                    }
                }
            }
        } else if (zIsConnected) {
        }
        AtomicBoolean atomicBoolean = c472025r.A0C;
        if (!z) {
            atomicBoolean.set(false);
            c472025r.A03.C8M(c472025r.A05(fbUserSession), c472025r.A06(fbUserSession), str);
            return;
        }
        atomicBoolean.set(true);
        C4J9 c4j9 = c472025r.A03;
        Preconditions.checkNotNull(c472025r.A05);
        int iOrdinal = c472025r.A06(fbUserSession).ordinal();
        if (iOrdinal == 4) {
            Preconditions.checkNotNull(c472025r.A05);
            if (!c472025r.A05.BV9()) {
                num = C0RG.A01;
            }
        } else if (iOrdinal == 3) {
            Preconditions.checkNotNull(c472025r.A05);
            if (!c472025r.A05.BV9()) {
                num = C0RG.A0N;
            }
        } else if (iOrdinal == 2) {
            if (c472025r.A06) {
                Preconditions.checkNotNull(c472025r.A05);
                if (c472025r.A05.BV9()) {
                }
            }
            num = C0RG.A0Y;
        } else if (iOrdinal != 1) {
            if (c472025r.A06) {
                Preconditions.checkNotNull(c472025r.A05);
                if (c472025r.A05.BV9()) {
                    num = C0RG.A0j;
                }
            }
            num = C0RG.A0C;
        } else {
            num = C0RG.A0u;
        }
        c4j9.CUN(c472025r.A05(fbUserSession), c472025r.A06(fbUserSession), num, str);
    }

    public static void A02(final FbUserSession fbUserSession, final C472025r c472025r, final String str) {
        if (c472025r.A0C.get()) {
            C18N.A14(c472025r.A08).execute(new Runnable() { // from class: X.3Yz
                public static final String __redex_internal_original_name = "ConnectionStatusNotificationController$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C472025r.A01(fbUserSession, c472025r, str);
                }
            });
        } else {
            ((ScheduledExecutorService) c472025r.A08.get()).schedule(new C3Z0(fbUserSession, c472025r, str), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
    }

    public static void A03(final FbUserSession fbUserSession, final C472025r c472025r, String str) throws Throwable {
        String strA00;
        if (c472025r.A05 == null) {
            C472325u c472325uA00 = c472025r.A00(fbUserSession);
            c472025r.A05 = (C4F2) (AbstractC472425v.A00() ? c472325uA00.A00 : c472325uA00.A01).get();
        }
        c472025r.A00(fbUserSession);
        if (!C472325u.A00().booleanValue()) {
            c472025r.A00(fbUserSession);
            strA00 = AbstractC472425v.A00() ? "com.facebook.orca.BANNER_CONNECTIVITY_CHANGED" : "com.facebook.orca.CONNECTIVITY_CHANGED";
        } else {
            if (!c472025r.A00(fbUserSession).A01().booleanValue()) {
                Preconditions.checkNotNull(c472025r.A05);
                c472025r.A04 = new AnonymousClass458() { // from class: X.3jI
                    @Override // p000X.AnonymousClass458
                    public final void Bu6(EnumC472825z enumC472825z) {
                        C472025r.A02(fbUserSession, c472025r, "channel_connectivity_changed");
                    }
                };
                c472025r.A05.CmC(fbUserSession, c472025r.A04, c472025r.A04(fbUserSession) ? EnumC472825z.A03 : EnumC472825z.A02);
                ((ScheduledExecutorService) c472025r.A08.get()).schedule(new C3Z0(fbUserSession, c472025r, str), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            }
            strA00 = AbstractC93724aA.A00(c472025r.A04(fbUserSession) ? 1042 : 1041);
        }
        C4EB c4ebA02 = c472025r.A01;
        if (c4ebA02 == null) {
            C1Dq c1DqA00 = C1Dq.A00(c472025r.A07.get());
            c1DqA00.A05(new C2vI(fbUserSession, c472025r, 4), strA00);
            c4ebA02 = c1DqA00.A02();
            c472025r.A01 = c4ebA02;
        }
        if (!c4ebA02.BaV()) {
            c472025r.A01.Cm1();
        }
        ((ScheduledExecutorService) c472025r.A08.get()).schedule(new C3Z0(fbUserSession, c472025r, str), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
    }

    @NeverInline
    private boolean A04(FbUserSession fbUserSession) throws Throwable {
        A00(fbUserSession);
        return C18N.A1X(C1CO.A08(), 36313287069932546L) && C18P.A1Z(this.A0D);
    }

    public C23N A05(FbUserSession fbUserSession) throws Throwable {
        if (this.A05 == null) {
            return C23N.A08;
        }
        A00(fbUserSession);
        return C472325u.A00().booleanValue() ? C23N.A07 : this.A05.Ag4();
    }

    public C23M A06(FbUserSession fbUserSession) throws Throwable {
        C23M c23m = C23M.A06;
        if (this.A05 == null) {
            return c23m;
        }
        A00(fbUserSession);
        if (C472325u.A00().booleanValue()) {
            return this.A05.AeM(A04(fbUserSession) ? EnumC472825z.A03 : EnumC472825z.A02);
        }
        return this.A05.Ag3();
    }

    public String A07(FbUserSession fbUserSession) {
        Preconditions.checkNotNull(this.A05);
        int iOrdinal = A06(fbUserSession).ordinal();
        return iOrdinal != 4 ? iOrdinal != 3 ? iOrdinal != 2 ? iOrdinal != 1 ? "ConnectionStatusNotification - Connected" : "ConnectionStatusNotification - Connected To Captive Portal" : "ConnectionStatusNotification - Connecting" : "ConnectionStatusNotification - Waiting To Connect" : "ConnectionStatusNotification - No Internet";
    }

    public void A08(FbUserSession fbUserSession) {
        this.A03 = null;
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        if (A00(fbUserSession).A01().booleanValue()) {
            C4EB c4eb2 = this.A01;
            if (c4eb2 != null) {
                c4eb2.DGl();
                return;
            }
            return;
        }
        C4F2 c4f2 = this.A05;
        if (c4f2 != null) {
            if (this.A04 != null) {
                c4f2.DGr(this.A04, A04(fbUserSession) ? EnumC472825z.A03 : EnumC472825z.A02);
            }
            this.A04 = null;
        }
    }

    public void A09(FbUserSession fbUserSession, Context context) {
        Preconditions.checkNotNull(this.A05);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("airplane_mode", Boolean.valueOf(this.A05.BV9()));
        ((C40201pD) this.A09.get()).A01("view", "button", A07(fbUserSession), mapA0w);
        ((C06I) this.A0B.get()).A01().A0B(context, new Intent("android.intent.action.VIEW", ((C3JH) this.A0A.get()).A00()));
    }

    public void A0A(FbUserSession fbUserSession, C4J9 c4j9, String str) throws Throwable {
        if (C18N.A1X(C1CO.A08(), 36313287069473789L)) {
            Preconditions.checkNotNull(c4j9);
            this.A03 = c4j9;
            if (this.A05 == null) {
                A00(fbUserSession);
                if (C18N.A1X(C1CO.A08(), 36313287068097522L)) {
                    toString();
                    RunnableC472125s runnableC472125s = new Runnable() { // from class: X.25s
                        public static final String __redex_internal_original_name = "ConnectionStatusNotificationController$$ExternalSyntheticLambda2";
                        public final /* synthetic */ FbUserSession A00;
                        public final /* synthetic */ C472025r A01;
                        public final /* synthetic */ String A02;

                        public /* synthetic */ RunnableC472125s(FbUserSession fbUserSession2, C472025r this, String str2) {
                            c472025r = this;
                            fbUserSession = fbUserSession2;
                            str = str2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            C472025r c472025r = c472025r;
                            FbUserSession fbUserSession2 = fbUserSession;
                            String str2 = str;
                            if (c472025r.A03 != null) {
                                c472025r.toString();
                                C472025r.A03(fbUserSession2, c472025r, str2);
                            }
                        }
                    };
                    C1IT c1it = (C1IT) C272118f.A01(67028);
                    C1I7 c1i7 = (C1I7) C18O.A0d(this.A02, 67032);
                    c1i7.A01 = runnableC472125s;
                    c1i7.A03("ConnectionStatusNotificationController");
                    c1i7.A02("ForUiThread");
                    c1it.A03(c1i7.A01(), "None");
                    return;
                }
            }
            A03(fbUserSession2, this, str2);
        }
    }
}
