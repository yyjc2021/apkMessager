package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class F0r extends AbstractC1518678r {
    public Context A00;
    public FbUserSession A01;
    public C34820Gfu A02;
    public C0M4 A03;
    public C0M4 A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025211;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        String str = this.A06;
        return str == null ? "NONE" : str;
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        String str = this.A05;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C34820Gfu c34820GfuA03 = ((GDQ) AbstractC272018e.A07(context, 82473)).A03(context, context.getString(2132025156));
        this.A02 = c34820GfuA03;
        c34820GfuA03.ABM();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "thread_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, BLV(), "cta_type");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        ListenableFuture listenableFutureA0t = AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31651EqE.class, "MarketplaceThreadBannerCTAServerMutation", null, "input", "fbandroid", -837401009, 384, 1304819490L, 1304819490L, false, true)));
        C1E6.A0C(this.A04, new EGA(8, context, fbUserSession, this), listenableFutureA0t);
    }
}
