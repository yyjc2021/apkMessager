package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GwB implements S2B {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ GSA A02;
    public final /* synthetic */ MarketplaceFeedbackPage A03;
    public final /* synthetic */ EnumC32438FKf A04;
    public final /* synthetic */ boolean A05;

    public GwB(FbUserSession fbUserSession, C41681s6 c41681s6, GSA gsa, MarketplaceFeedbackPage marketplaceFeedbackPage, EnumC32438FKf enumC32438FKf, boolean z) {
        this.A05 = z;
        this.A02 = gsa;
        this.A04 = enumC32438FKf;
        this.A03 = marketplaceFeedbackPage;
        this.A01 = c41681s6;
        this.A00 = fbUserSession;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        GSA gsa;
        if (this.A05 || (gsa = this.A02) == null) {
            return;
        }
        EnumC32438FKf enumC32438FKf = this.A04;
        MarketplaceFeedbackPage marketplaceFeedbackPage = this.A03;
        String str = marketplaceFeedbackPage.A04;
        C24750yX.A0C(this.A01.A0C);
        FbUserSession fbUserSession = this.A00;
        if (str != null && enumC32438FKf != EnumC32438FKf.A02) {
            String str2 = enumC32438FKf == EnumC32438FKf.A04 ? "YES_BOUGHT" : "NOT_BOUGHT";
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC93724aA.A00(151));
            C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
            C06T.A00(c06tA0Q, str2, "response");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, AbstractC93724aA.A00(263), AbstractC93724aA.A00(198));
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30932EeL.class, AbstractC93724aA.A00(777), null, "input", "fbandroid", 1667224908, 384, 54328281L, 54328281L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 485411502408030L);
            c1obA02.A04(c99824lLA02);
        }
        ImmutableList immutableList = marketplaceFeedbackPage.A00;
        C24750yX.A0C(immutableList);
        GSA.A01(fbUserSession, gsa, immutableList, false);
    }
}
