package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.N2m */
/* loaded from: classes9.dex */
public final class C48395N2m {
    public final C273418w A00 = C18N.A0L();

    public final String A00(String str) {
        String strBGH;
        if (C273418w.A0B(this.A00) != null) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
            C28061Ce c28061Ce = C1DM.A7l;
            if (fbSharedPreferencesA0B.BRj(c28061Ce) && (strBGH = C273418w.A0B(this.A00).BGH(c28061Ce)) != null) {
                return strBGH;
            }
        }
        return str;
    }

    public final String A01(String str) {
        String strBGH;
        if (C273418w.A0B(this.A00) != null) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
            C28061Ce c28061Ce = C1DM.A7m;
            if (fbSharedPreferencesA0B.BRj(c28061Ce) && (strBGH = C273418w.A0B(this.A00).BGH(c28061Ce)) != null) {
                return strBGH;
            }
        }
        return str;
    }

    public final void A02(Integer num) {
        C24750yX.A0G(num, 1);
        C18N.A1I(C273418w.A0B(this.A00).edit(), C1DM.A7W, true);
    }
}
