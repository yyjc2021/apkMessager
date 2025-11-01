package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Set;

/* renamed from: X.A1b, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21069A1b {
    public static final C21069A1b A00 = new C21069A1b();
    public static final Set A01 = AbstractC23750vr.A07(Pj8.A0l.mValue, Pj8.A0d.mValue);

    public final void A00(FbUserSession fbUserSession, String str) {
        C48c c48cPutBoolean;
        C24750yX.A0G(fbUserSession, 1);
        if (A01.contains(str)) {
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68620);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            C28051Cd c28051Cd = C1DM.A0T;
            int iAtr = fbSharedPreferencesA0W.Atr(c28051Cd, 0) + 1;
            if (iAtr <= 1) {
                c48cPutBoolean = fbSharedPreferencesA0W.edit();
                c48cPutBoolean.Ck8(c28051Cd, iAtr);
            } else {
                MP3 mp3 = (MP3) c29931LmA0L.get();
                if (!C18N.A1X(mp3.A00, 72342041132146848L) || iAtr >= C18N.A08(mp3.A00, 72623516108785040L)) {
                    return;
                }
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                c48cEdit.Ck8(c28051Cd, iAtr);
                c48cPutBoolean = c48cEdit.putBoolean(C1DM.A0U, true);
            }
            c48cPutBoolean.commit();
        }
    }
}
