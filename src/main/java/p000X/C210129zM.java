package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.Executor;

/* renamed from: X.9zM */
/* loaded from: classes5.dex */
public final class C210129zM {
    public static final void A00(FbUserSession fbUserSession, InterfaceC22027AeP interfaceC22027AeP) {
        C24750yX.A0G(fbUserSession, 1);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05(Property.ICON_TEXT_FIT_WIDTH, Integer.valueOf(C09670Ly.A01(AbstractC165617oR.A00(Resources.getSystem(), 40.0f))));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GV.class, null, "FbTifuSocialProofQuery", null, "fbandroid", null, -491234560, 0, 2346335049L, 2346335049L, false, true));
        ((AbstractC91064Mx) c84793wtA0F).A03 = 7200000L;
        c84793wtA0F.A04 = 86400000L;
        Executor executorA1F = AbstractC93734aB.A1F(16436);
        C1E6.A0E(new C191138zB(interfaceC22027AeP, 14), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F), executorA1F);
    }
}
