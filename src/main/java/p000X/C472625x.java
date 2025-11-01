package p000X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.25x */
/* loaded from: classes2.dex */
public final class C472625x implements C4F2 {
    public C23N A00;
    public C23M A01;
    public Optional A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C1SN A0A;
    public final Map A0B;
    public final Set A0C;
    public final Set A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C472625x() {
        C27801Bb c27801Bb = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65619);
        C27801Bb c27801Bb2 = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65620);
        C27801Bb c27801Bb3 = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131205);
        C271818c c271818c = new C271818c(65824);
        C271818c c271818c2 = new C271818c(69482);
        C271818c c271818c3 = new C271818c(16427);
        C271818c c271818c4 = new C271818c(67666);
        C1SN c1snA00 = C1SM.A00();
        this.A0C = new HashSet();
        this.A0D = new HashSet();
        HashMap map = new HashMap();
        this.A0B = map;
        this.A07 = c27801Bb;
        this.A06 = c27801Bb2;
        this.A05 = c271818c;
        this.A03 = c27801Bb3;
        this.A08 = c271818c2;
        this.A09 = c271818c3;
        this.A04 = c271818c4;
        this.A0A = c1snA00;
        C23M c23m = C23M.A02;
        this.A01 = c23m;
        this.A00 = C23N.A08;
        this.A02 = Absent.INSTANCE;
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        AbstractC272018e.A05(16732);
        C472325u c472325u = new C472325u(fbUserSessionA02, FbInjector.A00());
        this.A0G = C472325u.A00().booleanValue();
        this.A0E = C18N.A1X(C1CO.A08(), 36313287069604863L);
        this.A0F = c472325u.A01().booleanValue();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36313287069539326L);
        if (((FbNetworkManager) c271818c.get()).A0R() || !zA1X) {
            map.put(EnumC472825z.A02, c23m);
            map.put(EnumC472825z.A03, c23m);
        }
    }

    public static void A00(final FbUserSession fbUserSession, final C472625x c472625x, final EnumC472825z enumC472825z, final C23N c23n, final C23M c23m) {
        C18N.A14(c472625x.A09).execute(new Runnable() { // from class: X.5yf
            public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda1";

            /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[Catch: all -> 0x00b9, TryCatch #0 {, blocks: (B:18:0x0043, B:20:0x0051, B:21:0x0053, B:23:0x0057, B:25:0x0065, B:26:0x0067, B:28:0x006f, B:30:0x0073), top: B:49:0x0043, outer: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:33:0x007a A[Catch: all -> 0x00bb, TryCatch #1 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0017, B:10:0x001a, B:11:0x001d, B:15:0x003b, B:16:0x003e, B:17:0x0041, B:31:0x0076, B:33:0x007a, B:36:0x0085, B:37:0x00a0, B:39:0x00a4, B:41:0x00b0, B:45:0x00ba, B:18:0x0043, B:20:0x0051, B:21:0x0053, B:23:0x0057, B:25:0x0065, B:26:0x0067, B:28:0x006f, B:30:0x0073), top: B:51:0x000b, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00a4 A[Catch: all -> 0x00bb, TryCatch #1 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0017, B:10:0x001a, B:11:0x001d, B:15:0x003b, B:16:0x003e, B:17:0x0041, B:31:0x0076, B:33:0x007a, B:36:0x0085, B:37:0x00a0, B:39:0x00a4, B:41:0x00b0, B:45:0x00ba, B:18:0x0043, B:20:0x0051, B:21:0x0053, B:23:0x0057, B:25:0x0065, B:26:0x0067, B:28:0x006f, B:30:0x0073), top: B:51:0x000b, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b0 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0017, B:10:0x001a, B:11:0x001d, B:15:0x003b, B:16:0x003e, B:17:0x0041, B:31:0x0076, B:33:0x007a, B:36:0x0085, B:37:0x00a0, B:39:0x00a4, B:41:0x00b0, B:45:0x00ba, B:18:0x0043, B:20:0x0051, B:21:0x0053, B:23:0x0057, B:25:0x0065, B:26:0x0067, B:28:0x006f, B:30:0x0073), top: B:51:0x000b, inners: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Map map;
                EnumC472825z enumC472825z2;
                C472625x c472625x2 = c472625x;
                EnumC472825z enumC472825z3 = enumC472825z;
                C23M c23m2 = c23m;
                C23N c23n2 = c23n;
                synchronized (c472625x2) {
                    if (c23m2 == null) {
                        if (enumC472825z3 == EnumC472825z.A02) {
                            c23m2 = c472625x2.A0A.A02() ? C23M.A02 : C23M.A06;
                        } else {
                            int iA00 = ((C1SO) c472625x2.A04.get()).A00(((FbUserSessionImpl) C18O.A0C().A02()).A00);
                            c23m2 = iA00 != 1 ? iA00 != 2 ? C23M.A04 : C23M.A06 : C23M.A02;
                        }
                        if (!((FbNetworkManager) c472625x2.A05.get()).A0R()) {
                            c23m2 = C23M.A05;
                        }
                        if (c23m2 == C23M.A04 && ((NetChecker) c472625x2.A08.get()).A0C == EnumC82853sp.A02) {
                            c23m2 = C23M.A03;
                        }
                        map = c472625x2.A0B;
                        if (map.get(enumC472825z3) == c23m2 || c23n2 == C23N.A02) {
                            map.put(enumC472825z3, c23m2);
                            if (c472625x2.A0F) {
                                c472625x2.AeM(enumC472825z3);
                                C472625x.A01(c472625x2, enumC472825z3);
                            } else {
                                C23M c23mAeM = c472625x2.AeM(enumC472825z3);
                                Intent intentA08 = AnonymousClass001.A08(enumC472825z3 == EnumC472825z.A02 ? "com.facebook.orca.E2EE_BANNER_CONNECTIVITY_CHANGED" : "com.facebook.orca.OPEN_BANNER_CONNECTIVITY_CHANGED");
                                intentA08.putExtra("com.facebook.orca.NEW_CONNECTION_STATUS", c23mAeM);
                                intentA08.putExtra("com.facebook.orca.CONNECTION_STATUS_SOURCE", c23n2);
                                ((C49Y) c472625x2.A07.get()).Cur(intentA08);
                            }
                            enumC472825z2 = EnumC472825z.A02;
                            if (enumC472825z3 == enumC472825z2) {
                                C472625x.A02(c472625x2, c23n2, c472625x2.AeM(enumC472825z2));
                            }
                        }
                    } else {
                        if (!((FbNetworkManager) c472625x2.A05.get()).A0R()) {
                        }
                        if (c23m2 == C23M.A04) {
                            c23m2 = C23M.A03;
                        }
                        map = c472625x2.A0B;
                        if (map.get(enumC472825z3) == c23m2) {
                        }
                        map.put(enumC472825z3, c23m2);
                        if (c472625x2.A0F) {
                        }
                        enumC472825z2 = EnumC472825z.A02;
                        if (enumC472825z3 == enumC472825z2) {
                        }
                    }
                }
            }
        });
    }

    public static void A01(C472625x c472625x, EnumC472825z enumC472825z) {
        if (enumC472825z.ordinal() != 1) {
            Set set = c472625x.A0D;
            synchronized (set) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((AnonymousClass458) it.next()).Bu6(enumC472825z);
                }
            }
            return;
        }
        Set set2 = c472625x.A0C;
        synchronized (set2) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                ((AnonymousClass458) it2.next()).Bu6(enumC472825z);
            }
        }
    }

    public static void A02(C472625x c472625x, C23N c23n, C23M c23m) {
        if (c472625x.A02.isPresent() && c23m == c472625x.A01 && c23n != C23N.A02) {
            return;
        }
        c472625x.A02 = Optional.m407of(c472625x.A01);
        c472625x.A01 = c23m;
        c472625x.A00 = c23n;
        if (c472625x.A0G) {
            return;
        }
        Intent intent = new Intent("com.facebook.orca.BANNER_CONNECTIVITY_CHANGED");
        intent.putExtra("com.facebook.orca.NEW_CONNECTION_STATUS", c23m);
        intent.putExtra("com.facebook.orca.CONNECTION_STATUS_SOURCE", c23n);
        ((C49Y) c472625x.A07.get()).Cur(intent);
    }

    @Override // p000X.C4F2
    public C23M AeM(EnumC472825z enumC472825z) {
        Map map = this.A0B;
        return map.get(enumC472825z) == null ? C23M.A06 : (C23M) map.get(enumC472825z);
    }

    @Override // p000X.C4F2
    public C23M Ag3() {
        return (this.A01 == C23M.A04 && ((NetChecker) this.A08.get()).A0C == EnumC82853sp.A02) ? C23M.A03 : this.A01;
    }

    @Override // p000X.C4F2
    public C23N Ag4() {
        return this.A00;
    }

    @Override // p000X.C4F2
    public void BTJ(final FbUserSession fbUserSession) {
        C23M c23m;
        C23N c23n;
        C1Dq c1DqA00 = C1Dq.A00(this.A07.get());
        c1DqA00.A05(new C64262vd(fbUserSession, this, 0), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        C1SN c1sn = this.A0A;
        c1sn.A00(new InterfaceC90274Jd() { // from class: X.5f9
            @Override // p000X.InterfaceC90274Jd
            public void Bu8(String str, int i, String str2) {
            }

            @Override // p000X.InterfaceC90274Jd
            public void Bu9() {
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
                C472625x c472625x = this;
                if (c472625x.A0G) {
                    C472625x.A00(fbUserSession, c472625x, EnumC472825z.A02, C23N.A04, C23M.A06);
                    return;
                }
                C23M c23m2 = ((FbNetworkManager) c472625x.A05.get()).A0R() ? C23M.A06 : C23M.A05;
                Map map = c472625x.A0B;
                EnumC472825z enumC472825z = EnumC472825z.A02;
                map.put(enumC472825z, c23m2);
                C18N.A14(c472625x.A09).execute(new RunnableC118855ij(fbUserSession, c472625x, enumC472825z, c23m2));
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuB(int i, int i2, int i3) {
                C472625x c472625x = this;
                if (c472625x.A0G) {
                    C472625x.A00(fbUserSession, c472625x, EnumC472825z.A02, C23N.A04, C23M.A04);
                    return;
                }
                C23M c23m2 = ((FbNetworkManager) c472625x.A05.get()).A0R() ? C23M.A04 : C23M.A05;
                Map map = c472625x.A0B;
                EnumC472825z enumC472825z = EnumC472825z.A02;
                map.put(enumC472825z, c23m2);
                C18N.A14(c472625x.A09).execute(new RunnableC118855ij(fbUserSession, c472625x, enumC472825z, c23m2));
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuC(int i, int i2, String str, int i3, String str2) {
                C472625x c472625x = this;
                if (c472625x.A0G) {
                    C472625x.A00(fbUserSession, c472625x, EnumC472825z.A02, C23N.A04, C23M.A02);
                    return;
                }
                C23M c23m2 = ((FbNetworkManager) c472625x.A05.get()).A0R() ? C23M.A02 : C23M.A05;
                Map map = c472625x.A0B;
                EnumC472825z enumC472825z = EnumC472825z.A02;
                map.put(enumC472825z, c23m2);
                ((Executor) c472625x.A09.get()).execute(new RunnableC118855ij(fbUserSession, c472625x, enumC472825z, c23m2));
            }
        });
        boolean z = this.A0G;
        if (z) {
            ((C1SO) this.A04.get()).A01(new C46Z() { // from class: X.5ye
                @Override // p000X.C46Z
                public void BxR() {
                    C472625x c472625x = this;
                    if (c472625x.A0G) {
                        C472625x.A00(fbUserSession, c472625x, EnumC472825z.A03, C23N.A04, C23M.A02);
                    }
                }

                @Override // p000X.C46Z
                public void BxU() {
                    C472625x c472625x = this;
                    if (c472625x.A0G) {
                        C472625x.A00(fbUserSession, c472625x, EnumC472825z.A03, C23N.A04, C23M.A04);
                    }
                }

                @Override // p000X.C46Z
                public void C0r(Integer num, String str) {
                    C472625x c472625x = this;
                    if (c472625x.A0G) {
                        C472625x.A00(fbUserSession, c472625x, EnumC472825z.A03, C23N.A04, C23M.A06);
                    }
                }
            }, C1E5.A01);
        }
        C1Dq.A01(c1DqA00, new C64262vd(fbUserSession, this, 1), "com.facebook.common.netchecker.ACTION_NETCHECK_STATE_CHANGED");
        C1Dq.A01(C1Dq.A00(this.A06.get()), new C64262vd(fbUserSession, this, 2), "android.intent.action.AIRPLANE_MODE");
        if (z) {
            EnumC472825z enumC472825z = EnumC472825z.A02;
            C23N c23n2 = C23N.A04;
            A00(fbUserSession, this, enumC472825z, c23n2, null);
            A00(fbUserSession, this, EnumC472825z.A03, c23n2, null);
            return;
        }
        if (((FbNetworkManager) this.A05.get()).A0R()) {
            C23M c23m2 = c1sn.A02() ? C23M.A02 : C23M.A06;
            c23m = C23M.A02;
            if (c23m2 != c23m) {
                c23m = C23M.A06;
            }
            c23n = C23N.A04;
        } else {
            c23m = C23M.A05;
            c23n = C23N.A06;
        }
        A02(this, c23n, c23m);
    }

    @Override // p000X.C4F2
    public boolean BV9() {
        return Settings.Global.getInt((ContentResolver) this.A03.get(), "airplane_mode_on", 0) != 0;
    }

    @Override // p000X.C4F2
    public void CmC(final FbUserSession fbUserSession, final AnonymousClass458 anonymousClass458, EnumC472825z enumC472825z) {
        Runnable runnable;
        if (enumC472825z.ordinal() != 1) {
            Set set = this.A0D;
            synchronized (set) {
                set.add(anonymousClass458);
            }
            if (!this.A0E) {
                return;
            } else {
                runnable = new Runnable() { // from class: X.3Z2
                    public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C472625x c472625x = this;
                        AnonymousClass458 anonymousClass4582 = anonymousClass458;
                        EnumC472825z enumC472825z2 = EnumC472825z.A03;
                        c472625x.AeM(enumC472825z2);
                        anonymousClass4582.Bu6(enumC472825z2);
                    }
                };
            }
        } else {
            Set set2 = this.A0C;
            synchronized (set2) {
                set2.add(anonymousClass458);
            }
            if (!this.A0E) {
                return;
            } else {
                runnable = new Runnable() { // from class: X.3Z1
                    public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C472625x c472625x = this;
                        AnonymousClass458 anonymousClass4582 = anonymousClass458;
                        EnumC472825z enumC472825z2 = EnumC472825z.A02;
                        c472625x.AeM(enumC472825z2);
                        anonymousClass4582.Bu6(enumC472825z2);
                    }
                };
            }
        }
        C18N.A14(this.A09).execute(runnable);
    }

    @Override // p000X.C4F2
    public void DGr(AnonymousClass458 anonymousClass458, EnumC472825z enumC472825z) {
        if (enumC472825z.ordinal() != 1) {
            Set set = this.A0D;
            synchronized (set) {
                set.remove(anonymousClass458);
            }
        } else {
            Set set2 = this.A0C;
            synchronized (set2) {
                set2.remove(anonymousClass458);
            }
        }
    }

    @Override // p000X.C4F2
    public boolean DLU() {
        return this.A02.isPresent() && this.A02.get() == C23M.A02;
    }

    @Override // p000X.C4F2
    public boolean isConnected() {
        return this.A01 == C23M.A02;
    }
}
