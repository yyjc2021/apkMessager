package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;

/* renamed from: X.Gfn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34813Gfn implements C4Z9 {
    public final /* synthetic */ C66T A00;
    public final /* synthetic */ InterfaceC36334HOj A01;
    public final /* synthetic */ String A02;

    public C34813Gfn(C66T c66t, InterfaceC36334HOj interfaceC36334HOj, String str) {
        this.A02 = str;
        this.A00 = c66t;
        this.A01 = interfaceC36334HOj;
    }

    @Override // p000X.C4Z9
    public void C4b(String str) {
        C24750yX.A0G(str, 0);
        C18960nH.A0E("MediaReceiverFetchGraphQLFetcher", AbstractC10760Rg.A0Z("Fetching deidentified request params failed: ", str));
        this.A01.onFailure(ECF.A1I(str));
    }

    @Override // p000X.C4Z9
    public void CXj(C92434Tx c92434Tx) {
        C24750yX.A0G(c92434Tx, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String str = this.A02;
        graphQlQueryParamSetA0U.A06(AbstractC93724aA.A00(1533), str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30786Ebx.class, null, "MSGRMediaReceiverFetchDeidentifiedQuery", null, "fbandroid", null, -126794847, 1536, 456395311L, 456395311L, false, true));
        c84793wtA0F.A0D(c92434Tx.A00);
        c84793wtA0F.A0E(c92434Tx.A01);
        FbUserSession fbUserSession = this.A00.A00;
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        InterfaceC36334HOj interfaceC36334HOj = this.A01;
        c1obA02.ASb(new C30364EJw(interfaceC36334HOj, 3), new C34868Ggj(interfaceC36334HOj, str), c84793wtA0F);
    }
}
