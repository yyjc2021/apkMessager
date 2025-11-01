package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes7.dex */
public final class H70 implements U8a {
    public FYO A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        if (obj instanceof SOV) {
            FYO fyo = this.A00;
            FbUserSession fbUserSessionA0F = ECI.A0F(fyo.A02);
            C0M4 c0m4 = fyo.A01;
            C57261Sjt c57261SjtA09 = ((C50e) c0m4.get()).A09(fbUserSessionA0F, "headers_side_effects");
            if (c57261SjtA09 != null) {
                G34 g34 = (G34) fyo.A00.get();
                int iA06 = ((C50e) c0m4.get()).A06();
                String str = c57261SjtA09.A02;
                g34.A02.get();
                long j = iA06;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fos_headwind_side_effects_start");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
                    c62112rgA0A.A7f("extra", null);
                    c62112rgA0A.Beo();
                }
                String strA03 = ((C30851Pw) g34.A03.get()).A03();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "encrypted_subno");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, strA03, "logged_out_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                C1E6.A0C(g34.A01, new H8L(iA06, 0, fbUserSessionA0F, g34), AbstractC22359AkK.A0t(fbUserSessionA0F, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30735Eb8.class, "ZeroHeadersServerSideEffectsMutaton", null, "data", "fbandroid", 557988639, 96, 444926010L, 444926010L, false, true))));
            }
        }
    }
}
