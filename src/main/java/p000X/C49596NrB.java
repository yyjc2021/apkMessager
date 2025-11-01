package p000X;

import android.content.Context;
import android.location.Location;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.NrB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49596NrB implements InterfaceC44275Ktw, CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(C49596NrB.class);
    public static final String __redex_internal_original_name = "AddressPickerPlacesFetcher";
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.InterfaceC44275Ktw
    public ListenableFuture ATN(Location location, String str, String str2) {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(10);
        if (str != null && str.length() != 0) {
            c58472jeA0H.A0A("query", str);
        }
        C58472je c58472jeA0F = AbstractC44815L6u.A0F(location);
        AbstractC44815L6u.A0v(location, c58472jeA0F);
        c58472jeA0H.A06(c58472jeA0F, "viewer_coordinates");
        c58472jeA0H.A0A("provider", "HERE_THRIFT");
        c58472jeA0H.A0A("search_type", "STREET_PLACE_TYPEAHEAD");
        c58472jeA0H.A0A("integration_strategy", "STRING_MATCH");
        c58472jeA0H.A0A("result_ordering", "INTERLEAVE");
        c58472jeA0H.A0A("caller", "GRAPHQL");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "query_params");
        graphQlQueryParamSetA0U.A05(ECE.A00(187), 20);
        graphQlQueryParamSetA0U.A05("place_photo_size", Integer.valueOf(this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a)));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(LhH.class, null, "AddressLocationSearchQuery", null, "fbandroid", null, 595182695, 0, 1793956270L, 1793956270L, false, true));
        c84793wtA0F.A0C(604800L);
        c84793wtA0F.A0B(604800L);
        c84793wtA0F.A01 = A02;
        C1OB c1obA02 = C1O9.A02(this.A01);
        AbstractC93734aB.A1N(c84793wtA0F, 1645341882290020L);
        return AbstractC119455kA.A00(c1obA02.A03(c84793wtA0F));
    }
}
