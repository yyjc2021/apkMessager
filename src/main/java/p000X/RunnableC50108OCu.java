package p000X;

import android.location.Location;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadInput;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.OCu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50108OCu implements Runnable {
    public static final String __redex_internal_original_name = "AddressTypeAheadTextView$2";
    public final /* synthetic */ AddressTypeAheadTextView A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ String A02;

    public RunnableC50108OCu(AddressTypeAheadTextView addressTypeAheadTextView, FbUserSession fbUserSession, String str) {
        this.A00 = addressTypeAheadTextView;
        this.A01 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AddressTypeAheadTextView addressTypeAheadTextView = this.A00;
        addressTypeAheadTextView.A07 = null;
        FbUserSession fbUserSession = this.A01;
        String str = this.A02;
        C5LB c5lbA0b = AbstractC36439HSu.A0b(addressTypeAheadTextView.A04);
        MFF mff = MFF.FETCH_ADDRESS_SUGGESTIONS;
        C34001Fzm c34001Fzm = addressTypeAheadTextView.A01;
        AddressTypeAheadInput addressTypeAheadInput = addressTypeAheadTextView.A02;
        Location location = addressTypeAheadInput.A01;
        GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(10);
        graphQlCallInputA0H.A0A("query", str);
        if (location != null) {
            graphQlCallInputA0H.A06(AbstractC44815L6u.A0F(location), "viewer_coordinates");
        }
        graphQlCallInputA0H.A0A("search_type", addressTypeAheadInput.A05);
        graphQlCallInputA0H.A0A("provider", "HERE_THRIFT");
        graphQlCallInputA0H.A0A("caller", addressTypeAheadInput.A04);
        graphQlCallInputA0H.A0A("result_ordering", "INTERLEAVE");
        graphQlCallInputA0H.A0A("integration_strategy", "STRING_MATCH");
        ImmutableList immutableList = addressTypeAheadInput.A03;
        if (immutableList != null && !immutableList.isEmpty()) {
            graphQlCallInputA0H.A0B("country_filter", immutableList);
        }
        C64352vo c64352voA00 = C64352vo.A00(1);
        c64352voA00.A02(graphQlCallInputA0H, "address");
        c64352voA00.A09("limit", 10);
        c64352voA00.A09("place_photo_size", c34001Fzm.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        c5lbA0b.A04(LWn.A00(addressTypeAheadTextView, 0), C2AA.A01(new ECW(c34001Fzm, 0), c1obA02.A03(c84793wtA0e)), mff);
    }
}
