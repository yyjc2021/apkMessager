package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.location.Location;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.NrC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49597NrC implements InterfaceC44275Ktw, CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(C49597NrC.class);
    public static final String __redex_internal_original_name = "NearbyPlaceGraphQLFetcher";
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.InterfaceC44275Ktw
    public ListenableFuture ATN(Location location, String str, String str2) throws Resources.NotFoundException {
        C64352vo c64352voA00 = C64352vo.A00(52);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        if (str != null && str.length() != 0) {
            c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str, "query");
        }
        C58472je c58472jeA0F = AbstractC44815L6u.A0F(location);
        AbstractC44815L6u.A0v(location, c58472jeA0F);
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        c06tA02.A0I(c58472jeA0F.A03(), "viewer_coordinates");
        if (str2 == null || str2.length() == 0) {
            C18960nH.A0E(__redex_internal_original_name, "callerPlatform is null. This may cause query results to be empty");
        } else {
            C06T.A00(c06tA02, str2, "caller_platform");
        }
        GraphQlQueryParamSet.A00(c06tA02, c64352voA00.A00, "search_params");
        c64352voA00.A09(AbstractC22351AkC.A00(694), this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
        C84793wt c84793wtA00 = C84793wt.A00(C64352vo.A00(52));
        GraphQlQueryParamSet graphQlQueryParamSet = c64352voA00.A00;
        Preconditions.checkNotNull(graphQlQueryParamSet);
        c84793wtA00.A0N.A03(graphQlQueryParamSet);
        c84793wtA00.A0C(300L);
        c84793wtA00.A0B(300L);
        c84793wtA00.A01 = A02;
        C1OB c1obA02 = C1O9.A02(this.A01);
        AbstractC93734aB.A1N(c84793wtA00, 1645341882290020L);
        return AbstractC119455kA.A00(c1obA02.A03(c84793wtA00));
    }
}
