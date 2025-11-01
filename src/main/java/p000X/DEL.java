package p000X;

import android.preference.Preference;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DEL implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f1168$t;
    public final Object A00;

    @NeverInline
    public DEL(C27382Cty c27382Cty, int i) {
        this.f1168$t = i;
        this.A00 = c27382Cty;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        C22F c22fA0U;
        long jA00;
        C48c c48cA02;
        int i = this.f1168$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                c22fA0U = AbstractC22356AkH.A0U(((C27382Cty) obj).A08);
                jA00 = -1;
                c48cA02 = C22F.A02(c22fA0U);
                c48cA02.CkB(AbstractC462821t.A00(c22fA0U, C1DM.A6K), jA00);
                break;
            case 1:
                C27382Cty c27382Cty = (C27382Cty) obj;
                c22fA0U = AbstractC22356AkH.A0U(c27382Cty.A08);
                jA00 = C273418w.A00(c27382Cty.A05) - 86400000;
                c48cA02 = C22F.A02(c22fA0U);
                c48cA02.CkB(AbstractC462821t.A00(c22fA0U, C1DM.A6K), jA00);
                break;
            default:
                C22F c22fA0U2 = AbstractC22356AkH.A0U(((C27382Cty) obj).A08);
                C48c c48cA022 = C22F.A02(c22fA0U2);
                c48cA022.CkB(AbstractC462821t.A00(c22fA0U2, C1DM.A6Y), -1L);
                c48cA022.commitImmediately();
                C48c c48cA023 = C22F.A02(c22fA0U2);
                c48cA023.Ck8(AbstractC462821t.A00(c22fA0U2, C1DM.A6X), 0);
                c48cA023.commitImmediately();
                c48cA02 = C22F.A02(c22fA0U2);
                c48cA02.Ck8(AbstractC462821t.A00(c22fA0U2, C1DM.A6W), 0);
                break;
        }
        c48cA02.commitImmediately();
        return true;
    }
}
