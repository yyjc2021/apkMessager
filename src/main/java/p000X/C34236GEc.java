package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.location.model.NearbyPlace;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GEc */
/* loaded from: classes7.dex */
public final class C34236GEc {
    public static final void A00(FbUserSession fbUserSession, EZI ezi, InterfaceC36338HOn interfaceC36338HOn, NearbyPlace nearbyPlace, String str) {
        if (str != null) {
            ezi.A0A("online_third_party_url", str);
            ezi.A0B("flags", ImmutableList.m411of((Object) "ONLINE"));
        } else if (nearbyPlace != null) {
            ezi.A0A("location_name", nearbyPlace.A07);
            if (!nearbyPlace.A09) {
                ezi.A0A(AbstractC50862Ofx.A00(35), nearbyPlace.A06);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, nearbyPlace.A01, Location.LATITUDE);
                C06T.A00(c06tA0Q, nearbyPlace.A02, "longitude");
                AbstractC22354AkF.A1B(c06tA0Q, ezi, "location_latlong");
            }
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C1E6.A0E(EDM.A00(interfaceC36338HOn, 14), AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30870EdL.class, "CreateEventMutation", null, "input", "fbandroid", -613697818, 192, 581957842L, 581957842L, false, true))), AbstractC22358AkJ.A10());
    }
}
