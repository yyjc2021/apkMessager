package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class NLM {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A00 = AbstractC93744aC.A0H();

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("headwind/");
        A02 = c28061CeA06;
        A03 = c28061CeA06.A06("storage/");
    }

    public static final NLM A00() {
        return new NLM();
    }

    public String[] A01(C28051Cd c28051Cd) {
        C0M4 c0m4 = this.A01;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
        long jAxM = fbSharedPreferencesA0Q2.AxM(C18N.A0S(c28051Cd, "createdAtMs"), -1L);
        if (fbSharedPreferencesA0Q2.Atr(C18N.A0S(c28051Cd, "ttlMs"), 0) + jAxM < C18P.A0D(this.A00) && jAxM != -1) {
            C48c c48cEdit = fbSharedPreferencesA0Q2.edit();
            c48cEdit.Cph(c28051Cd);
            c48cEdit.commitImmediately();
        }
        return new String[]{fbSharedPreferencesA0Q.BGI(C18N.A0S(c28051Cd, String.valueOf(0)), ""), fbSharedPreferencesA0Q.BGI(C18N.A0S(c28051Cd, String.valueOf(1)), ""), fbSharedPreferencesA0Q.BGI(C18N.A0S(c28051Cd, String.valueOf(2)), ""), fbSharedPreferencesA0Q.BGI(C18N.A0S(c28051Cd, String.valueOf(3)), "")};
    }
}
