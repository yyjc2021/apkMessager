package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandFetcher;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes9.dex */
public final class Nya implements OnDemandFetcher {
    public final C273418w A01 = ECF.A0a();
    public final C273418w A00 = C273318u.A00(131655);

    @Override // com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandFetcher
    public /* bridge */ /* synthetic */ Object ATn(BTO bto, InterfaceC50469OUg interfaceC50469OUg, InterfaceC09350Kg interfaceC09350Kg) throws NumberFormatException {
        InterfaceC50847OfJ interfaceC50847OfJ = (InterfaceC50847OfJ) interfaceC50469OUg;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        N1k n1kA00 = ((C118995iy) C273418w.A0D(this.A00)).A00(fbUserSessionA03);
        String strA0i = C18P.A0i();
        if (n1kA00 != null) {
            String str = bto.A02;
            n1kA00.A01("FETCH_START", strA0i, AbstractC93754aD.A0y("nux_ids", C18N.A13(str).toString(), C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "push_fetcher")), null, Long.parseLong(str));
        }
        String strA0A = C23Z.A0A(((InterstitialTrigger) bto.A00).A00);
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        C58472je c58472jeAM8 = interfaceC50847OfJ.AM8();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String str2 = bto.A02;
        C24750yX.A0G(str2, 0);
        graphQlQueryParamSetA0U.A06("nux_id", str2);
        graphQlQueryParamSetA0U.A06("qp_trigger", strA0A);
        graphQlQueryParamSetA0U.A01(c84883x4.A00(), "nt_context");
        graphQlQueryParamSetA0U.A01(c58472jeAM8, "qp_trigger_context");
        if (interfaceC50847OfJ instanceof NyO) {
            graphQlQueryParamSetA0U.A06("promotion_id", ((NyO) interfaceC50847OfJ).A03);
        }
        C84783ws c84783ws = new C84783ws(Lj2.class, null, "PushOnDemandQuickPromotion", null, "fbandroid", null, 1625957602, 0, 767772318L, 767772318L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, -338181066);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        FbInjector.A00();
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSessionA03, c84793wtA07);
        C2C4 c2c4 = new C2C4();
        C273418w.A0J(this.A01, new C49934O4t(fbUserSessionA03, bto, this, c2c4, strA0i, 1), settableFutureA0T);
        return c2c4.AAi(interfaceC09350Kg);
    }
}
