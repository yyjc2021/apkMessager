package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class HVV {
    public static final synchronized TriState A00(FbSharedPreferences fbSharedPreferences) {
        return fbSharedPreferences.AcA(HVU.A08);
    }

    public static final String A01(FbSharedPreferences fbSharedPreferences, HVT hvt, HVR hvr) {
        C24750yX.A0I(hvr, fbSharedPreferences);
        if (hvt != null) {
            C28051Cd c28051Cd = HVU.A07;
            String strBGH = fbSharedPreferences.BGH(c28051Cd);
            if (strBGH == null) {
                strBGH = hvr.toString();
            }
            C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, AbstractC10760Rg.A0N(((FbUserSessionImpl) ((C19p) C273418w.A0D(hvt.A00)).A02()).A02, '/'));
            String strBGH2 = fbSharedPreferences.BGH(c28051CdA0K);
            if (strBGH2 != null) {
                strBGH = strBGH2;
            }
            c28051CdA0K.toString();
            if (strBGH != null) {
                return strBGH;
            }
        }
        String strBGH3 = fbSharedPreferences.BGH(HVU.A07);
        return strBGH3 == null ? hvr.toString() : strBGH3;
    }

    public static final synchronized void A02(FbSharedPreferences fbSharedPreferences, HVT hvt, HVR hvr) {
        C24750yX.A0G(hvr, 2);
        if (hvt == null) {
            try {
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.CkF(HVU.A07, hvr.toString());
                c48cEdit.commit();
            } catch (Throwable th) {
            }
        } else {
            synchronized (hvt) {
                try {
                    C28051Cd c28051Cd = HVU.A07;
                    C48c c48cEdit2 = fbSharedPreferences.edit();
                    String string = hvr.toString();
                    c48cEdit2.CkF(c28051Cd, string);
                    c48cEdit2.commit();
                    C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, AbstractC10760Rg.A0N(((FbUserSessionImpl) ((C19p) C273418w.A0D(hvt.A00)).A02()).A02, '/'));
                    c28051CdA0S.toString();
                    C48c c48cEdit3 = fbSharedPreferences.edit();
                    c48cEdit3.CkF(c28051CdA0S, string);
                    c48cEdit3.commit();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static final synchronized void A03(FbSharedPreferences fbSharedPreferences, HVR hvr) {
        C24750yX.A0G(hvr, 1);
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.CkF(HVU.A05, hvr.toString());
        c48cEdit.commit();
    }
}
