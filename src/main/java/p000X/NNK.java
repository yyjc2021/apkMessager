package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class NNK {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = C273518x.A00(131079);

    public static C48c A00(NNK nnk) {
        return A01(nnk).edit();
    }

    public static final FbSharedPreferences A01(NNK nnk) {
        return C273418w.A0B(nnk.A00);
    }

    public static final C28051Cd A02(NNK nnk, String str) {
        return ((C29051Hk) C273418w.A0D(nnk.A01)).A04(C18O.A0K(AbstractC47482Mir.A00, "tabs/"), str);
    }

    public final void A03(int i) {
        C48c c48cA00 = A00(this);
        c48cA00.Ck8(A02(this, "ads_tab_count"), i);
        c48cA00.commit();
    }

    public final void A04(int i) {
        C48c c48cA00 = A00(this);
        c48cA00.Ck8(A02(this, "tab_count"), i);
        c48cA00.commit();
    }
}
