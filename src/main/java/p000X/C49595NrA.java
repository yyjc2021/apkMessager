package p000X;

import android.location.Location;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.NrA */
/* loaded from: classes9.dex */
public final class C49595NrA implements InterfaceC44275Ktw {
    public FbUserSession A00;
    public C273418w A01;

    @Override // p000X.InterfaceC44275Ktw
    public ListenableFuture ATN(Location location, String str, String str2) {
        String str3 = str;
        Preconditions.checkNotNull(location);
        C48673NGf c48673NGf = new C48673NGf(new Location(location));
        Location location2 = c48673NGf.A00;
        double latitude = location2.getLatitude();
        double longitude = location2.getLongitude();
        C1OB c1ob = (C1OB) AbstractC29061Hl.A06(this.A00, 16586);
        Double dValueOf = Double.valueOf(latitude);
        Double dValueOf2 = Double.valueOf(longitude);
        Double dValueOf3 = c48673NGf.A02() != null ? Double.valueOf(r0.floatValue()) : null;
        Double dValueOf4 = Double.valueOf(((C48308Mz1) C273418w.A0D(this.A01)).A01(c48673NGf) / 1000.0d);
        ImmutableList immutableList = AbstractC47567MkX.A00;
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(111);
        if (dValueOf != null) {
            c58472jeA0H.A08(com.facebook.location.platform.api.Location.LATITUDE, dValueOf);
        }
        if (dValueOf2 != null) {
            c58472jeA0H.A08("longitude", dValueOf2);
        }
        if (dValueOf3 != null) {
            c58472jeA0H.A08(com.facebook.location.platform.api.Location.ACCURACY, dValueOf3);
        }
        if (dValueOf4 != null) {
            c58472jeA0H.A08("stale_time", dValueOf4);
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(83);
        if (str == null) {
            str3 = "";
        }
        c58472jeA0H2.A0A("query", str3);
        c58472jeA0H2.A06(c58472jeA0H, "viewer_coordinates");
        c58472jeA0H2.A0A("caller_platform", "FB_LOCATION_PICKER");
        graphQlQueryParamSetA0U.A01(c58472jeA0H2, "input");
        return AbstractC119455kA.A00(c1ob.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45613Lgu.class, null, "PlaceTypeaheadSearchQuery", null, "fbandroid", null, -863957184, 0, 2322600865L, 2322600865L, false, true))));
    }
}
