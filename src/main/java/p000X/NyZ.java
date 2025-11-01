package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandFetcher;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class NyZ implements OnDemandFetcher {
    public final C273418w A01 = ECF.A0a();
    public final Context A00 = FbInjector.A00();

    @Override // com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandFetcher
    public /* bridge */ /* synthetic */ Object ATn(BTO bto, InterfaceC50469OUg interfaceC50469OUg, InterfaceC09350Kg interfaceC09350Kg) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String strA0A = C23Z.A0A(((InterstitialTrigger) bto.A00).A00);
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        C30841Pv c30841Pv = (C30841Pv) C272118f.A01(65570);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        String str = bto.A02;
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("nux_id", str);
        graphQlQueryParamSetA0U.A06("qp_trigger", strA0A);
        graphQlQueryParamSetA0U.A01(c84883x4.A00(), "nt_context");
        graphQlQueryParamSetA0U.A06("device_id", AbstractC44810L6p.A0j(c30851Pw));
        graphQlQueryParamSetA0U.A06("family_device_id", c30841Pv.A03(C1QL.A0k));
        graphQlQueryParamSetA0U.A06("locale", c1d3.A01());
        graphQlQueryParamSetA0U.A01(((InterfaceC50847OfJ) interfaceC50469OUg).AM8(), "qp_trigger_context");
        C84783ws c84783ws = new C84783ws(C45718Liy.class, null, "OnDemandQuickPromotion", null, "fbandroid", null, -1423957648, 0, 2235312063L, 2235312063L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSessionA03, AbstractC22354AkF.A07(c84783ws));
        C2C4 c2c4 = new C2C4();
        C273418w.A0J(this.A01, new LGU(17, c2c4, this, fbUserSessionA03), settableFutureA0T);
        return c2c4.AAi(interfaceC09350Kg);
    }
}
