package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.21k */
/* loaded from: classes2.dex */
public final class C462021k {
    public boolean A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public C462021k(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A07 = C273518x.A00(67219);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67918);
        this.A03 = C273518x.A00(131160);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 82260);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66213);
    }

    @NeverInline
    public static int A00(C462021k c462021k) {
        return A01(c462021k).A06();
    }

    @NeverInline
    public static final NP1 A01(C462021k c462021k) {
        return (NP1) C273418w.A0D(c462021k.A06);
    }

    public static final AnonymousClass223 A02(C462021k c462021k) {
        return (AnonymousClass223) c462021k.A07.A00.get();
    }

    @NeverInline
    public static boolean A03(C462021k c462021k) {
        return A04(c462021k, A01(c462021k).A08(), A02(c462021k).A02());
    }

    @NeverInline
    public static final boolean A04(C462021k c462021k, long j, long j2) {
        return C273418w.A00(c462021k.A03) - j >= j2 * 86400000;
    }

    public final void A05() {
        if (A02(this).A0A()) {
            A01(this).A0C();
            A01(this).A0A();
            A01(this).A09();
            A01(this).A0D(C18N.A1V(AbstractC62132rj.A03(), A02(this).A06(), 36315726622238812L) ? 2 : 1);
            A01(this).A07();
            A01(this).A06();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A06(C21n c21n, Set set) {
        boolean z;
        if ((c21n == null || c21n.equals(C21n.A04)) && A02(this).A0A()) {
            InterfaceC90164Io interfaceC90164IoA06 = A02(this).A06();
            C1DO c1doA03 = AbstractC62132rj.A03();
            if (C18N.A1V(c1doA03, interfaceC90164IoA06, 36315726622238812L)) {
                A01(this).A0B();
                if (set != null && !set.contains(CLS.A08)) {
                    return false;
                }
                if (!this.A01) {
                    if (A03(this) && A00(this) == 1 && A01(this).A07() == 2 && A03(this) && A00(this) == 1) {
                        z = true;
                        if (A01(this).A07() != 2) {
                        }
                        if (!A03(this)) {
                        }
                        ((C22A) C273418w.A0D(this.A04)).A0H(2, false);
                    } else {
                        z = false;
                        if ((!A03(this) && A00(this) == 2 && A01(this).A07() == 2 && A03(this) && A00(this) == 2 && A01(this).A07() == 2) || z) {
                            ((C22A) C273418w.A0D(this.A04)).A0H(2, true);
                            return false;
                        }
                        ((C22A) C273418w.A0D(this.A04)).A0H(2, false);
                    }
                }
                if (this.A01) {
                    return true;
                }
                if (A01(this).A08() == 0 && A00(this) == 0 && A01(this).A07() == 0) {
                    InterfaceC90164Io interfaceC90164IoA062 = A02(this).A06();
                    C24750yX.A0D(c1doA03);
                    boolean zA1V = C18N.A1V(c1doA03, interfaceC90164IoA062, 36315726622238812L);
                    NP1 np1A01 = A01(this);
                    long jA08 = A01(this).A08();
                    int iA00 = A00(this);
                    if (zA1V) {
                        np1A01.A0E(jA08, iA00, 2);
                        return true;
                    }
                    np1A01.A0E(jA08, iA00, 1);
                } else if (A04(this, A01(this).A08(), A02(this).A03()) && A00(this) == 0 && A01(this).A07() == 2 && A04(this, A01(this).A08(), A02(this).A03()) && A00(this) == 0 && A01(this).A07() == 2) {
                    return true;
                }
                C273418w.A0H(this.A03);
                A01(this).A08();
                A01(this).A06();
                A01(this).A07();
                return false;
            }
        }
        return false;
    }
}
