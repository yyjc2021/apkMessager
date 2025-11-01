package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.3Jb */
/* loaded from: classes2.dex */
public final class C70073Jb {
    public final C273418w A01 = C273518x.A00(16437);
    public final Context A05 = FbInjector.A00();
    public final C273418w A02 = C273518x.A00(131098);
    public final C273418w A03 = C273318u.A00(66216);
    public final C273418w A00 = C273318u.A00(131655);
    public final NOi A04 = new NOi();

    public final void A00(FbUserSession fbUserSession, ImmutableList immutableList, String str) {
        String strA0i = C18P.A0i();
        N1k n1kA00 = ((C118995iy) C273418w.A0D(this.A00)).A00(fbUserSession);
        if (n1kA00 != null) {
            n1kA00.A01("FETCH_START", strA0i, C05A.A0D(C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_fetcher"), C18N.A17("nux_ids", immutableList.toString())), null, 0L);
        }
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        C30841Pv c30841Pv = (C30841Pv) C272118f.A01(65570);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        graphQlQueryParamSet.A07("nux_ids", immutableList);
        graphQlQueryParamSet.A06("device_id", C30851Pw.A00(c30851Pw).A01);
        graphQlQueryParamSet.A06("family_device_id", c30841Pv.A03(C1QL.A0k));
        graphQlQueryParamSet.A06("locale", c1d3.A01());
        SettableFuture settableFutureA06 = C1O9.A02(fbUserSession).A06(C18O.A0F(graphQlQueryParamSet, new C84783ws(C32D.class, null, "FetchQuickPromotions", null, "fbandroid", null, -493975843, 0, 614419262L, 614419262L, false, true)));
        C273418w.A0J(this.A01, new C3VJ(fbUserSession, immutableList, n1kA00, this, str, strA0i, 1), settableFutureA06);
    }
}
