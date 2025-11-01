package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.466 */
/* loaded from: classes3.dex */
public final class AnonymousClass466 {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public final C1Ae A00;
    public final C273418w A01 = C273518x.A00(65663);

    static {
        C4JC c4jcA06 = C1DM.A2X.A06("stella/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A03 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("paired_user_id");
        C24750yX.A0C(c4jcA062);
        A02 = (C28051Cd) c4jcA062;
    }

    public AnonymousClass466(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    public final void A00(String str) {
        C48c c48cA0A = C273418w.A0A(this.A01);
        C28051Cd c28051Cd = A02;
        if (str == null || str.length() == 0) {
            str = (String) AbstractC272018e.A09(this.A00.A00.A00, 66274);
        }
        c48cA0A.CkF(c28051Cd, str);
        c48cA0A.commit();
    }

    public final boolean A01() {
        String strBGH = ((FbSharedPreferences) this.A01.A00.get()).BGH(A02);
        if (strBGH == null) {
            strBGH = "";
        }
        return strBGH.equals(AbstractC272018e.A09(this.A00.A00.A00, 66274));
    }
}
