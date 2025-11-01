package p000X;

import android.os.Bundle;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DAP {
    public final C273418w A02;
    public final C273418w A04;
    public final C0K4 A05;
    public final C273418w A00 = AbstractC22354AkF.A0E();
    public final C273418w A06 = C273318u.A00(82185);
    public final C273418w A03 = C273518x.A00(82164);
    public final C273418w A01 = C273318u.A00(67914);

    public DAP() {
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29304DqT.A00);
        this.A05 = c0k4A00;
        this.A04 = AbstractC22358AkJ.A0R(c0k4A00, 82162);
        this.A02 = AbstractC22358AkJ.A0R(this.A05, 82261);
    }

    public static final C468224d A00(DAP dap) {
        return (C468224d) C273418w.A0D(dap.A06);
    }

    public static final C46093Lq2 A01(Bundle bundle, Class cls, boolean z) {
        C46093Lq2 c46093Lq2 = new C46093Lq2();
        c46093Lq2.A01 = cls;
        c46093Lq2.A03 = !z;
        c46093Lq2.A02 = z;
        c46093Lq2.A00 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46093Lq2;
    }

    public static C46093Lq2 A02(Class cls, boolean z) {
        return A01(null, cls, z);
    }

    public static final boolean A03(DAP dap, Set set) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(dap.A03);
        if (set.contains(CLS.A08) || set.contains(CLS.A0E)) {
            return false;
        }
        c0m4A0I.get();
        return !set.contains(CLS.A06);
    }

    public final C46093Lq2 A04() {
        C22F c22fA00 = C468224d.A00(A00(this));
        C48c c48cA02 = C22F.A02(c22fA00);
        AbstractC22362AkN.A1R(c22fA00, c48cA02, C1DM.A7N);
        c48cA02.commitImmediately();
        C22F.A04(c22fA00);
        return null;
    }

    public final boolean A05(Set set) {
        if (!A03(this, set)) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        return C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(c0m4), 2342158735826167831L) && ((AnonymousClass223) c0m4.get()).A0C() && C18O.A1Y(AbstractC22357AkI.A0U(this.A04).A00(), true);
    }
}
