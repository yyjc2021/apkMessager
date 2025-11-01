package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.common.appcontext.AppContext;
import java.util.concurrent.TimeUnit;

/* renamed from: X.CzB */
/* loaded from: classes6.dex */
public final class C27641CzB {
    public final C273418w A03 = C273318u.A00(82522);
    public final C273418w A02 = C273518x.A00(66034);
    public final C273418w A01 = AbstractC22354AkF.A0G();
    public final InterfaceC056402f A00 = C29101Hq.A00.A00(AppContext.A01());

    public final Integer A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        int iA08 = C18N.A08(AbstractC165617oR.A0Q(this.A02), 72621686457238322L);
        for (Integer num : C0RG.A00(5)) {
            if (AbstractC27680Czp.A00(num) == iA08) {
                return num;
            }
        }
        return C0RG.A00;
    }

    public final void A01(Context context, String str) {
        AbstractC93754aD.A1K(context, str);
        C27264Crc c27264Crc = (C27264Crc) C273418w.A0D(this.A03);
        if (!C18N.A1X(AbstractC22358AkJ.A0m(AbstractC22357AkI.A0P(c27264Crc.A01), c27264Crc.A00), 36324810459994019L)) {
            ((CWU) C273418w.A0D(c27264Crc.A03)).A00(str);
        }
        C26750Cix c26750Cix = (C26750Cix) C273418w.A0D(c27264Crc.A02);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("nux_type", str);
        graphQlQueryParamSetA0U.A03("is_consented");
        try {
            AbstractC93744aC.A0T(c26750Cix.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BFJ.class, "UpdateAIStudioNUXConsent", null, null, "fbandroid", 850196432, 0, 1243060928L, 1243060928L, false, true))).get(1000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
    }

    public final boolean A02(Context context, String str) {
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        C24750yX.A0G(context, 0);
        C27264Crc c27264Crc = (C27264Crc) C273418w.A0D(this.A03);
        if (!str.equals("AI_STUDIO_ENGAGEMENT_NUX_CONSENT") || !C18N.A1X(AbstractC22358AkJ.A0m(AbstractC22357AkI.A0P(c27264Crc.A01), c27264Crc.A00), 36324810460059556L)) {
            C0M4 c0m4 = c27264Crc.A01.A00;
            C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
            FbUserSession fbUserSession = c27264Crc.A00;
            boolean zA1X = C18N.A1X(AbstractC22358AkJ.A0m(c34781eiA0R, fbUserSession), 36324810459994019L);
            C0M4 c0m42 = c27264Crc.A03.A00;
            CWU cwu = (CWU) c0m42.get();
            if (!zA1X) {
                return AbstractC22355AkG.A1X(C273418w.A0B(cwu.A01), (C29071Hm) AbstractC29061Hl.A06(cwu.A00, 131496), D48.A01.A00(str, null));
            }
            long jA0B = AbstractC22355AkG.A1X(C273418w.A0B(cwu.A01), (C29071Hm) AbstractC29061Hl.A06(cwu.A00, 131496), D48.A01.A00(str, null)) ? C18N.A0B(AbstractC22358AkJ.A0m(AbstractC22355AkG.A0R(c0m4), fbUserSession), 36606285436821412L) : 0L;
            C26750Cix c26750Cix = (C26750Cix) C273418w.A0D(c27264Crc.A02);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("nux_type", str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23551BCq.class, null, "GetAIStudioNUXConsentStatus", null, "fbandroid", null, -459610724, 0, 3244489105L, 3244489105L, false, true));
            c84793wtA0F.A0B(jA0B);
            c84793wtA0F.A0C(jA0B);
            try {
                objA0u = (GraphQLResult) AbstractC93744aC.A0T(c26750Cix.A00, c84793wtA0F).get(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                objA0u = AbstractC22352AkD.A0u(th);
            }
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23550BCp.class, 420779778, -107402396)) == null || !C24750yX.areEqual(String.valueOf(ht4A0J.A0h(CM4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1573834968)), str) || ht4A0J.A0h(EnumC39968Ixp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 212855852) != EnumC39968Ixp.CONSENTED) {
                return false;
            }
            ((CWU) c0m42.get()).A00(str);
        }
        return true;
    }

    public final boolean A03(FbUserSession fbUserSession) {
        Integer num;
        C24750yX.A0G(fbUserSession, 0);
        int iA08 = C18N.A08(AbstractC165617oR.A0Q(this.A02), 72621686457238322L);
        Integer[] numArrA00 = C0RG.A00(5);
        int length = numArrA00.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                num = C0RG.A00;
                break;
            }
            num = numArrA00[i];
            if (AbstractC27680Czp.A00(num) == iA08) {
                break;
            }
            i++;
        }
        return AbstractC26274Caj.A00(num);
    }
}
