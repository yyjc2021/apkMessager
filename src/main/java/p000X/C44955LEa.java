package p000X;

import com.facebook.endtoend.EndToEnd;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.LEa */
/* loaded from: classes9.dex */
public final class C44955LEa {
    public final C0M4 A01 = C271918d.A00(256);
    public final C0M4 A00 = C271918d.A00(131832);
    public final C0M4 A02 = C271818c.A00(16474);

    @NeverInline
    public C44955LEa() {
    }

    public static int A00(C44955LEa c44955LEa, MJG mjg) {
        c44955LEa.A02.get();
        if (AbstractC28351Dx.A01 || EndToEnd.isRunningEndToEndTest()) {
            return -1;
        }
        C48700NLm c48700NLmA0g = AbstractC44812L6r.A0g(c44955LEa.A01, mjg);
        if (c48700NLmA0g.A02()) {
            return c48700NLmA0g.A04 - 1;
        }
        if (!C48700NLm.A00(c48700NLmA0g)) {
            return -1;
        }
        C0M4 c0m4 = c48700NLmA0g.A07;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051Cd = c48700NLmA0g.A00;
        int iAtr = fbSharedPreferencesA0Q.Atr(c28051Cd, -1);
        if (iAtr < 0) {
            String str = c48700NLmA0g.A01;
            if (str == null) {
                str = c48700NLmA0g.A0C;
            }
            iAtr = AbstractC47261MfA.A00(AbstractC44812L6r.A12(c48700NLmA0g.A09), str);
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.Ck8(c28051Cd, iAtr);
            c48cA0V.commit();
        }
        List list = c48700NLmA0g.A02;
        if (!list.isEmpty()) {
            return AbstractC47260Mf9.A00(iAtr, c48700NLmA0g.A05, list);
        }
        int i = c48700NLmA0g.A05;
        int i2 = c48700NLmA0g.A04;
        int iFloor = (int) Math.floor(iAtr / i);
        if (iFloor < i2) {
            return iFloor;
        }
        return -1;
    }

    public int A01(MJG mjg) {
        int iA00 = A00(this, mjg);
        if (iA00 != -1 && !AbstractC44812L6r.A0g(this.A01, mjg).A02()) {
            C48684NKh.A01((C48684NKh) this.A00.get(), mjg.name, mjg.A00(iA00), true);
        }
        return iA00;
    }

    public int A02(MJG mjg, String str) {
        this.A02.get();
        if (AbstractC28351Dx.A01 || EndToEnd.isRunningEndToEndTest()) {
            return -1;
        }
        C0M4 c0m4 = this.A01;
        int iA01 = AbstractC44812L6r.A0g(c0m4, mjg).A01(str);
        if (iA01 != -1 && !AbstractC44812L6r.A0g(c0m4, mjg).A02()) {
            C48684NKh.A00((C48684NKh) this.A00.get(), mjg.name, str, mjg.A00(iA01), true);
        }
        return iA01;
    }

    public int A03(MJG mjg, boolean z) {
        int iA00 = A00(this, mjg);
        if (iA00 != -1 && !AbstractC44812L6r.A0g(this.A01, mjg).A02() && z) {
            C48684NKh.A01((C48684NKh) this.A00.get(), mjg.name, mjg.A00(iA00), false);
        }
        return iA00;
    }
}
