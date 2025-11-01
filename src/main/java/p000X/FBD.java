package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBD extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A02);
        G4v g4v = (G4v) C273418w.A0D(this.A01);
        if (((LFt) g4v.A01.get()).A02().isEmpty()) {
            return false;
        }
        C0M4 c0m4 = g4v.A03;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28061Ce c28061Ce = G4v.A07;
        TriState triStateAcA = fbSharedPreferencesA0Q.AcA(c28061Ce);
        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
        C28061Ce c28061Ce2 = G4v.A06;
        String strBGI = fbSharedPreferencesA0Q2.BGI(c28061Ce2, null);
        FbSharedPreferences fbSharedPreferencesA0Q3 = C18N.A0Q(c0m4);
        C28061Ce c28061Ce3 = G4v.A08;
        long jAxM = fbSharedPreferencesA0Q3.AxM(c28061Ce3, 0L);
        Object obj = ((LFt) g4v.A01.get()).A02().get(0);
        if (strBGI != null && strBGI.equals(obj) && triStateAcA.asBoolean() && C18P.A0E(g4v.A04) < jAxM + 259200000) {
            return true;
        }
        C0M4 c0m42 = g4v.A01;
        if (((LFt) c0m42.get()).A02().isEmpty()) {
            return false;
        }
        String str = (String) ((LFt) c0m42.get()).A02().get(0);
        C0M4 c0m43 = g4v.A03;
        C18N.A0Q(c0m43).AcA(c28061Ce);
        long jAxM2 = C18N.A0Q(c0m43).AxM(c28061Ce3, 0L);
        String strBGI2 = C18N.A0Q(c0m43).BGI(c28061Ce2, null);
        if (C18P.A0E(g4v.A04) < jAxM2 + 259200000 && strBGI2 != null && strBGI2.equals(str)) {
            return false;
        }
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "email");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C30670Ea5.class, null, "GmailAcquisitionQPGraphQL", null, "fbandroid", null, 440944085, 0, 3047010565L, 3047010565L, false, true));
        c84793wtA0F.A04 = 0L;
        c84793wtA0F.A0F(false);
        C85303yD c85303yDA0A = ECG.A0A(fbUserSessionA04, c84793wtA0F);
        C1E6.A0C(g4v.A02, new H8G(str, g4v, 0), c85303yDA0A);
        return false;
    }
}
