package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.24j */
/* loaded from: classes2.dex */
public final class C468824j {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;
    public final C273418w A05;

    public C468824j(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A05 = C273318u.A00(67914);
        this.A02 = C273518x.A00(67221);
        this.A00 = C273518x.A00(131160);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82163);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82162);
    }

    @NeverInline
    public static final C22F A00(C468824j c468824j) {
        return (C22F) C273418w.A0D(c468824j.A05);
    }

    @NeverInline
    public static InterfaceC90164Io A01(C0M4 c0m4) {
        return (InterfaceC90164Io) ((C23D) c0m4.get()).A00.A00.get();
    }

    private final boolean A02(long j) {
        long j2 = j * 60000;
        long jA00 = C273418w.A00(this.A00);
        C22F c22fA00 = A00(this);
        return j2 > jA00 - C22F.A03(c22fA00).AxM(AbstractC462821t.A00(c22fA00, C1DM.A6Y), -1L);
    }

    public final Integer A03() {
        return A00(this).A09() == 0 ? C0RG.A0C : A00(this).A09() == 1 ? C0RG.A0N : A00(this).A09() == 2 ? C0RG.A0Y : C0RG.A0j;
    }

    public final void A04(C21n c21n) {
        if (c21n == C21n.A04) {
            ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C23D) this.A02.A00.get()).A00.A00.get())).Ac4(36324024482288759L);
        }
    }

    public final boolean A05(C21n c21n) {
        C0M4 c0m4 = this.A02.A00;
        if ((((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C23D) c0m4.get()).A00.A00.get())).Ac4(36324024480978032L) || ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C23D) c0m4.get()).A00.A00.get())).Ac4(36324024481633395L)) && c21n == C21n.A03) {
            C21y c21y = (C21y) C273418w.A0D(this.A01);
            C21y.A04(c21y);
            InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) c21y.A0G.getValue();
            if ((interfaceC89114Dn instanceof C463522c) && !AnonymousClass001.A1U(((C463522c) interfaceC89114Dn).A00)) {
                long jA0B = C18N.A0B(A01(c0m4), 36605499457740468L) * 60000;
                C0M4 c0m42 = this.A00.A00;
                long jA0F = C18P.A0F(c0m42);
                C22F c22fA00 = A00(this);
                FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA00);
                C28061Ce c28061Ce = C1DM.A6K;
                if (jA0B <= jA0F - fbSharedPreferencesA03.AxM(AbstractC462821t.A00(c22fA00, c28061Ce), -1L)) {
                    return true;
                }
                ((InterfaceC17960lN) c0m42.get()).now();
                C22F c22fA002 = A00(this);
                C22F.A03(c22fA002).AxM(AbstractC462821t.A00(c22fA002, c28061Ce), -1L);
                return false;
            }
        }
        return false;
    }

    public final boolean A06(C21n c21n) {
        if (A05(c21n)) {
            Set setA01 = ((C469124m) C273418w.A0D(this.A03)).A01();
            if (setA01 == null) {
                return true;
            }
            if (AbstractC12100Xa.A0y(AbstractC061104s.A03(CLS.A0E, CLS.A00), setA01).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A07(C21n c21n, Set set) {
        if (c21n == C21n.A04) {
            C0M4 c0m4 = this.A02.A00;
            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C23D) c0m4.get()).A00.A00.get())).Ac4(36324024481240178L) && A00(this).A09() <= 2) {
                if (A00(this).A09() == 0 || !((A00(this).A09() == 1 && A02(C18N.A0B(A01(c0m4), 36605499458002614L))) || (A00(this).A09() == 2 && A02(C18N.A0B(A01(c0m4), 36605499458068151L))))) {
                    if (set != null) {
                        if (AbstractC12100Xa.A0y(AbstractC061104s.A03(CLS.A0E, CLS.A00), set).isEmpty()) {
                            FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(A00(this));
                            C28061Ce c28061Ce = C1DM.A6W;
                            if (C18N.A05(fbSharedPreferencesA03, AbstractC462821t.A00(r0, c28061Ce)) < C18N.A0B(A01(c0m4), 36605499458789051L)) {
                                return set == null || set.contains(CLS.A0E);
                            }
                            C22F c22fA00 = A00(this);
                            C18N.A05(C22F.A03(c22fA00), AbstractC462821t.A00(c22fA00, c28061Ce));
                            ((MobileConfigUnsafeContext) A01(c0m4)).AxI(36605499458789051L);
                        }
                    }
                    C22F c22fA002 = A00(this);
                    C48c c48cA02 = C22F.A02(c22fA002);
                    c48cA02.Ck8(AbstractC462821t.A00(c22fA002, C1DM.A6X), 3);
                    c48cA02.commitImmediately();
                    return false;
                }
                C273418w.A0H(this.A00);
                C22F c22fA003 = A00(this);
                C22F.A03(c22fA003).AxM(AbstractC462821t.A00(c22fA003, C1DM.A6Y), -1L);
            }
        }
        return false;
    }
}
