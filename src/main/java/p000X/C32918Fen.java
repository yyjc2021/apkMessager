package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Fen */
/* loaded from: classes7.dex */
public final class C32918Fen {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final void A00(FbUserSession fbUserSession, C45I c45i) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A09(this.A00.A00.A00, 66026);
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("caller_name", "fx_company_identity_switcher");
        String strA04 = ((C30841Pv) C273418w.A0D(this.A02)).A04(C1QL.A1C);
        if (strA04 == null) {
            strA04 = "";
        }
        graphQlQueryParamSetA0U.A06("family_device_id", strA04);
        C273418w.A0G(this.A01);
        C1DO c1do = C1DO.A09;
        C1BN.A0A();
        if (C18N.A1V(c1do, C1CO.A03(), 72340585138099772L)) {
            graphQlQueryParamSetA0U.A07("included_account_types", AbstractC16250gj.A1H("FACEBOOK", "INSTAGRAM", "THREADS"));
        }
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30737EbA.class, null, "XAVSwitcherBadgingDataQuery", null, "fbandroid", null, 1742251408, 0, 3224048558L, 3224048558L, false, true));
        c84793wtA0F.A04 = 15000L;
        ((AbstractC91064Mx) c84793wtA0F).A03 = 15000L;
        AbstractC93734aB.A1N(c84793wtA0F, 1085642755668917L);
        SettableFuture settableFutureA06 = c1obA0M.A06(c84793wtA0F);
        ECH.A0d(this.A04).A05(c45i, ECJ.A0Z(this.A03, ECW.A01(new HV6(this, 31), 3), settableFutureA06), "FxFBMasterAccountNetworkManager_SwitcherQuery", C273418w.A0E(this.A03));
    }
}
