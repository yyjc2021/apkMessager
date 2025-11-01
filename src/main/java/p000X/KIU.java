package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes8.dex */
public final class KIU implements InterfaceC60105U8f {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ L6X A02;
    public final /* synthetic */ C42024Ju1 A03;

    public KIU(Context context, FbUserSession fbUserSession, L6X l6x, C42024Ju1 c42024Ju1) {
        this.A03 = c42024Ju1;
        this.A02 = l6x;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC60105U8f
    public void CQN(C57261Sjt c57261Sjt, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C42024Ju1 c42024Ju1 = this.A03;
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, c42024Ju1.A0Q);
        graphQlQueryParamSetA0U.A06("encrypted_subno", c57261Sjt != null ? c57261Sjt.A02 : "");
        graphQlQueryParamSetA0U.A06(TraceFieldType.NetworkType, AbstractC36438HSt.A0v(c42024Ju1.A0M));
        graphQlQueryParamSetA0U.A06("qpl_join_id", this.A02.Aup());
        C84783ws c84783ws = new C84783ws(I7Q.class, null, "FetchZeroNTAutoflexZBDDialogUpsellUnitQuery", null, "fbandroid", null, 1840432128, 0, 3964974525L, 3964974525L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, -338181066);
        ECG.A1R(c1f6, 109250890);
        ECG.A1R(c1f6, 1735518709);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C1E6.A0C(c42024Ju1.A0I, KJX.A01(this, 35), AbstractC36439HSu.A0O(this.A01, c84793wtA07).A03(c84793wtA07));
    }
}
