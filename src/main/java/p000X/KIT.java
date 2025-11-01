package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes8.dex */
public final class KIT implements InterfaceC60105U8f {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C42024Ju1 A02;
    public final /* synthetic */ String A03;

    public KIT(Context context, FbUserSession fbUserSession, C42024Ju1 c42024Ju1, String str) {
        this.A02 = c42024Ju1;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC60105U8f
    public void CQN(C57261Sjt c57261Sjt, boolean z) {
        String str = c57261Sjt != null ? c57261Sjt.A02 : "";
        C42024Ju1 c42024Ju1 = this.A02;
        C34065G2t c34065G2t = (C34065G2t) c42024Ju1.A0L.get();
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        String strA0v = AbstractC36438HSt.A0v(c42024Ju1.A0M);
        String str2 = this.A03;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("encrypted_subno", str);
        graphQlQueryParamSetA0U.A06(TraceFieldType.NetworkType, strA0v);
        graphQlQueryParamSetA0U.A06("zbd_state", XplatRemoteAsset.UNKNOWN);
        C24750yX.A0G(str2, 0);
        graphQlQueryParamSetA0U.A06("feature_key", str2);
        graphQlQueryParamSetA0U.A04("headers_triggered", Boolean.valueOf(z));
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, (C84883x4) c34065G2t.A01.get());
        C84783ws c84783ws = new C84783ws(I7X.class, null, "ZeroFullPageUpgradeIntentQuery", null, "fbandroid", null, 1152690782, 0, 1898949788L, 1898949788L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        C1E6.A0C(c34065G2t.A00, new EGA(33, context, fbUserSession, c34065G2t), AbstractC36439HSu.A0O(fbUserSession, c84793wtA07).A06(c84793wtA07));
    }
}
