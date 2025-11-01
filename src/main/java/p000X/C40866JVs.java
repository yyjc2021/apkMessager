package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JVs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40866JVs {
    public final C273418w A00 = C273518x.A00(69041);

    public final String A00(FbUserSession fbUserSession, C56522SCd c56522SCd) {
        if (c56522SCd == null || c56522SCd.A0S() == null || fbUserSession == null) {
            return "off";
        }
        C273418w.A0G(this.A00);
        JSB jsb = (JSB) C1C7.A05(fbUserSession, 115033);
        boolean zA00 = AbstractC40460JFd.A00(c56522SCd);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(jsb.A01);
        if (zA00) {
            String strBGH = fbSharedPreferencesA0B.BGH(HVU.A04);
            if (strBGH != null) {
                return strBGH;
            }
            C273418w.A0G(jsb.A02);
            return "asr";
        }
        String strBGH2 = fbSharedPreferencesA0B.BGH(HVU.A0C);
        if (strBGH2 != null) {
            return strBGH2;
        }
        C273418w.A0G(jsb.A02);
        String string = ((C1D3) C273418w.A0D(jsb.A00)).A04().toString();
        C24750yX.A0F(string);
        return string;
    }
}
