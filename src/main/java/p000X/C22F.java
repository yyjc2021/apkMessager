package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.22F */
/* loaded from: classes2.dex */
public final class C22F {
    public final C273418w A02 = C273518x.A00(131160);
    public final C273418w A03 = C273518x.A00(65663);
    public final C273418w A04 = C273318u.A00(67220);
    public final C273418w A01 = C273518x.A00(67219);
    public final C273418w A00 = C273518x.A00(65725);

    @NeverInline
    public static final InterfaceC17960lN A00(C22F c22f) {
        return (InterfaceC17960lN) c22f.A02.A00.get();
    }

    public static final C462721s A01(C22F c22f) {
        return (C462721s) c22f.A04.A00.get();
    }

    @NeverInline
    public static C48c A02(C22F c22f) {
        return A03(c22f).edit();
    }

    public static final FbSharedPreferences A03(C22F c22f) {
        return (FbSharedPreferences) c22f.A03.A00.get();
    }

    public static final void A04(C22F c22f) {
        FbSharedPreferences fbSharedPreferencesA03 = A03(c22f);
        C28061Ce c28061Ce = C1DM.A7Q;
        int iA05 = C18N.A05(fbSharedPreferencesA03, AbstractC462821t.A00(c22f, c28061Ce));
        C48c c48cA02 = A02(c22f);
        c48cA02.Ck8(AbstractC462821t.A00(c22f, c28061Ce), iA05 + 1);
        c48cA02.commitImmediately();
    }

    private final boolean A05() {
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) this.A01.A00.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        long jA04 = C065606s.A04(AbstractC065506r.A03(C06q.A06, ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201601498865L)));
        long jA0B = A0B();
        return jA0B != 0 && jA0B + jA04 < A00(this).now();
    }

    private final boolean A06() {
        FbSharedPreferences fbSharedPreferencesA03 = A03(this);
        C28061Ce c28061Ce = C1DM.A6L;
        Long lValueOf = fbSharedPreferencesA03.BRj(AbstractC462821t.A01(A01(this), c28061Ce)) ? Long.valueOf(A03(this).AxM(AbstractC462821t.A01(A01(this), c28061Ce), 0L)) : null;
        if (lValueOf == null) {
            return true;
        }
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) this.A01.A00.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        return A00(this).now() - lValueOf.longValue() > C065606s.A04(AbstractC065506r.A03(C06q.A06, ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201601695474L)));
    }

    public final int A07() {
        return A03(this).Atr(AbstractC462821t.A01(A01(this), C1DM.A6O), 0);
    }

    public final int A08() {
        return C18N.A05(A03(this), AbstractC462821t.A00(this, C1DM.A7Q));
    }

    @NeverInline
    public final int A09() {
        return C18N.A05(A03(this), AbstractC462821t.A00(this, C1DM.A6X));
    }

    @NeverInline
    public final long A0A() {
        long jAxM = A03(this).AxM(AbstractC462821t.A00(this, C1DM.A5u), -1L);
        if (jAxM == -1) {
            return 0L;
        }
        return jAxM;
    }

    public final long A0B() {
        return A03(this).AxM(AbstractC462821t.A01(A01(this), C1DM.A6Z), 0L);
    }

    public final Long A0C() {
        FbSharedPreferences fbSharedPreferencesA03 = A03(this);
        C28061Ce c28061Ce = C1DM.A5x;
        if (fbSharedPreferencesA03.BRj(AbstractC462821t.A00(this, c28061Ce))) {
            return Long.valueOf(C18O.A06(A03(this), AbstractC462821t.A00(this, c28061Ce)));
        }
        return null;
    }

    public final Long A0D() {
        FbSharedPreferences fbSharedPreferencesA03 = A03(this);
        C28061Ce c28061Ce = C1DM.A6B;
        if (fbSharedPreferencesA03.BRj(AbstractC462821t.A00(this, c28061Ce))) {
            return Long.valueOf(C18O.A06(A03(this), AbstractC462821t.A00(this, c28061Ce)));
        }
        return null;
    }

    @NeverInline
    public final void A0E() {
        C48c c48cA02 = A02(this);
        c48cA02.Co4(AbstractC462821t.A00(this, C1DM.A61));
        c48cA02.commitImmediately();
        A02(this).putBoolean(AbstractC462821t.A00(this, C1DM.A5z), true).commitImmediately();
    }

    public final void A0F() {
        A04(this);
        A02(this).putBoolean(AbstractC462821t.A00(this, C1DM.A7K), true).commitImmediately();
    }

    @NeverInline
    public final void A0G() {
        A02(this).putBoolean(AbstractC462821t.A00(this, C1DM.A7L), true).commitImmediately();
    }

    public final void A0H() {
        C48c c48cA02 = A02(this);
        Iterator it = AbstractC16250gj.A1H(C1DM.A7K, C1DM.A7Q, C1DM.A7N, C1DM.A5x, C1DM.A6B, C1DM.A6C, C1DM.A7L, C1DM.A6O, C1DM.A6Z, C1DM.A6a, C1DM.A5v, C1DM.A5u, C1DM.A5r, C1DM.A5w, C1DM.A5s, C1DM.A5t, C1DM.A5o, C1DM.A5p, C1DM.A5q, C1DM.A7E, C1DM.A5a, C1DM.A5Z, C1DM.A6R, C1DM.A6Q).iterator();
        while (it.hasNext()) {
            c48cA02.Co4(AbstractC462821t.A00(this, (C28061Ce) it.next()));
        }
        c48cA02.commitImmediately();
    }

    public final void A0I() {
        FbSharedPreferences fbSharedPreferencesA03 = A03(this);
        C28061Ce c28061Ce = C1DM.A5x;
        if (fbSharedPreferencesA03.BRj(AbstractC462821t.A00(this, c28061Ce))) {
            return;
        }
        C48c c48cA02 = A02(this);
        c48cA02.CkB(AbstractC462821t.A00(this, c28061Ce), A00(this).now());
        c48cA02.commitImmediately();
    }

    public final void A0J() {
        FbSharedPreferences fbSharedPreferencesA03 = A03(this);
        C28061Ce c28061Ce = C1DM.A5Z;
        long jAxM = fbSharedPreferencesA03.AxM(AbstractC462821t.A00(this, c28061Ce), -1L);
        FbSharedPreferences fbSharedPreferencesA032 = A03(this);
        C28061Ce c28061Ce2 = C1DM.A5a;
        int iA05 = C18N.A05(fbSharedPreferencesA032, AbstractC462821t.A00(this, c28061Ce2));
        C48c c48cA02 = A02(this);
        c48cA02.Ck8(AbstractC462821t.A00(this, c28061Ce2), iA05 + 1);
        if (jAxM == -1) {
            c48cA02.CkB(AbstractC462821t.A00(this, c28061Ce), A00(this).now());
        }
        c48cA02.commitImmediately();
    }

    public final void A0K(boolean z) {
        A02(this).putBoolean(AbstractC462821t.A00(this, C1DM.A5v), z).commitImmediately();
    }

    @NeverInline
    public final boolean A0L() {
        return C18N.A1W(A03(this), AbstractC462821t.A00(this, C1DM.A5v));
    }

    public final boolean A0M() {
        return A03(this).BRj(AbstractC462821t.A00(this, C1DM.A5x));
    }

    public final boolean A0N() {
        return A03(this).Ac7(AbstractC462821t.A01(A01(this), C1DM.A7K), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0O(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (A0N()) {
            if (!C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(this.A01.A00), 36315726624139371L) || !A05() || !A06()) {
                if (!A0N() || !A05() || !A06()) {
                    return false;
                }
                if (!C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(this.A01.A00), 36315726626039934L)) {
                    return false;
                }
            }
        }
        return true;
    }
}
