package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicHeader;

/* renamed from: X.2bp */
/* loaded from: classes2.dex */
public final class C54492bp {
    public final C02P A02 = (C02P) C272118f.A01(131141);
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(65750);

    public final ImmutableList A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        String strA01 = A01(fbUserSession);
        if (strA01 == null || AbstractC18130li.A0Q(strA01)) {
            return null;
        }
        return ImmutableList.m411of((Object) new BasicHeader(ECE.A00(132), strA01));
    }

    public final String A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C02P c02p = this.A02;
        if (c02p == C02P.A0Q || c02p == C02P.A0X) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873419517591606L, "");
        }
        return null;
    }

    public final String A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C02P c02p = this.A02;
        String str = null;
        if (c02p == C02P.A0Q || c02p == C02P.A0X || c02p == C02P.A0D) {
            String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873419517657143L, "");
            C02P c02p2 = C02P.A0D;
            if (c02p != c02p2 || (strBGE != null && strBGE.length() != 0)) {
                str = strBGE;
            }
            C0M4 c0m4 = this.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28051Cd c28051Cd = C1DM.A2i;
            String strBGH = fbSharedPreferencesA0R.BGH(c28051Cd);
            long jA01 = C273418w.A01(this.A01);
            FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
            C28051Cd c28051Cd2 = C1DM.A2j;
            long jAxM = jA01 - fbSharedPreferencesA0R2.AxM(c28051Cd2, jA01);
            if (jAxM != 0) {
                if (jAxM >= 0) {
                    long j = 14400000;
                    if (c02p == c02p2) {
                        long jA0B = C18N.A0B(C1CO.A08(), 36599748496528502L);
                        if (jA0B >= 0) {
                            j = jA0B * 3600000;
                        }
                    }
                    if (jAxM <= j) {
                        return strBGH;
                    }
                }
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Co4(c28051Cd2);
                c48cA0U.Co4(c28051Cd);
                c48cA0U.commit();
                return str;
            }
        }
        return str;
    }
}
