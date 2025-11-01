package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KIV implements InterfaceC60105U8f {

    /* renamed from: $t */
    public final int f2432$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    public KIV(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        this.f2432$t = i;
        this.A00 = obj4;
        this.A01 = obj3;
        this.A04 = str;
        this.A03 = obj2;
        this.A02 = obj;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC60105U8f
    public void CQN(C57261Sjt c57261Sjt, boolean z) {
        if (this.f2432$t == 0) {
            String str = c57261Sjt != null ? c57261Sjt.A02 : "";
            L6X l6x = (L6X) this.A03;
            if (l6x != null) {
                l6x.BiQ("dialog_bloks_wait_for_headers_for_upsell_done");
            }
            C41661JlK.A00((Context) this.A01, l6x, (C41661JlK) this.A00, this.A04, str, (Function0) this.A02, this.A05);
            return;
        }
        C42024Ju1 c42024Ju1 = (C42024Ju1) this.A00;
        String strBGI = C18N.A0Q(c42024Ju1.A0D).BGI(C18N.A0T(((C28991He) c42024Ju1.A0N.get()).A0L), XplatRemoteAsset.UNKNOWN);
        InterfaceC44580Kz0 interfaceC44580Kz0 = (InterfaceC44580Kz0) this.A01;
        String strAup = interfaceC44580Kz0 != null ? interfaceC44580Kz0.Aup() : null;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, c42024Ju1.A0Q);
        graphQlQueryParamSetA0U.A06("feature_key", String.valueOf(this.A04));
        graphQlQueryParamSetA0U.A06("encrypted_subno", c57261Sjt != null ? c57261Sjt.A02 : "");
        graphQlQueryParamSetA0U.A06(TraceFieldType.NetworkType, AbstractC36438HSt.A0v(c42024Ju1.A0M));
        graphQlQueryParamSetA0U.A04("headers_triggered", Boolean.valueOf(z));
        graphQlQueryParamSetA0U.A06("zbd_state", strBGI);
        graphQlQueryParamSetA0U.A06("qpl_join_id", strAup);
        C84783ws c84783ws = new C84783ws(I7U.class, null, "FetchZeroNTUpgradeViewQuery", null, "fbandroid", null, -410948070, 0, 3506542230L, 3506542230L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, -338181066);
        ECG.A1R(c1f6, 109250890);
        ECG.A1R(c1f6, 1735518709);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C85303yD c85303yDA03 = AbstractC36439HSu.A0O((FbUserSession) this.A03, c84793wtA07).A03(c84793wtA07);
        c42024Ju1.A05 = c85303yDA03;
        C1E6.A0C(c42024Ju1.A0I, new C37819Hy1(this, 16), c85303yDA03);
    }
}
