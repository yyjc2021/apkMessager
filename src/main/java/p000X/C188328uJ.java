package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.8uJ */
/* loaded from: classes5.dex */
public final class C188328uJ {
    public final C273418w A00 = C18N.A0L();

    public static final int A00(C188328uJ c188328uJ) {
        C0M4 c0m4 = c188328uJ.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = AbstractC1735188k.A01;
        if (fbSharedPreferencesA0R.BRj(c28051Cd)) {
            int iAtr = C18N.A0R(c0m4).Atr(c28051Cd, 0);
            int i = 1;
            if (iAtr != 1) {
                i = 2;
                if (iAtr != 2) {
                }
            }
            return i;
        }
        return 0;
    }
}
