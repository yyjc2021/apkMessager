package p000X;

import android.content.res.Resources;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.location.platform.api.Location;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Place;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GiK */
/* loaded from: classes7.dex */
public final class C34967GiK implements InterfaceC44516Kxy {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    public static final C58462jc A00(LatLng latLng) {
        Object obj = HTY.A01;
        C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "Location", 1057028869);
        c64zA0R.A06(Location.LATITUDE, latLng == null ? 0.0d : latLng.A00);
        c64zA0R.A06("longitude", latLng != null ? latLng.A01 : 0.0d);
        C58462jc c58462jc = (C58462jc) c64zA0R.getResult(C58462jc.class, 1057028869);
        C24750yX.A0C(c58462jc);
        return c58462jc;
    }

    private void A01(InterfaceC36416HRw interfaceC36416HRw, Message message) {
        C5QQ c5qq = (C5QQ) this.A03.get();
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("live_location_mini_app");
        C5QV c5qv = C5QV.A0K;
        this.A01.get();
        c5qq.A0P(c5qv, message, navigationTriggerA03, "live_location_mini_app", C35571gD.A00(this.A00));
        C18N.A14(this.A04).execute(new HC1(interfaceC36416HRw, this));
    }

    @Override // p000X.InterfaceC44516Kxy
    public void AXt(InterfaceC36417HRx interfaceC36417HRx, double d, double d2) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(92);
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(36);
        c58472jeA0H2.A08(Location.LATITUDE, Double.valueOf(d));
        c58472jeA0H2.A08("longitude", Double.valueOf(d2));
        c58472jeA0H.A0B("gps_points", ImmutableList.m411of((Object) c58472jeA0H2));
        c58472jeA0H.A0A("caller", AbstractC22351AkC.A00(339));
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "params");
        SettableFuture settableFutureA06 = ((C1OB) C1C7.A04(this.A00, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31649EqC.class, null, "LocationSharingReverseGeocodeQuery", null, "fbandroid", null, 321340317, 0, 73118635L, 73118635L, false, true)));
        C1E6.A0C(this.A04, new H8I(interfaceC36417HRx, this, d, d2), settableFutureA06);
    }

    @Override // p000X.InterfaceC44516Kxy
    public void D7D(InterfaceC36416HRw interfaceC36416HRw, Address address, String str) throws Resources.NotFoundException {
        com.facebook.locationsharing.core.models.Location location = address.A00;
        A6P a6p = (A6P) this.A02.get();
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKeyA01 = C8A2.A01(str);
        LatLng latLng = new LatLng(location.A00, location.A01);
        C5QF c5qfA04 = A6P.A04(fbUserSession, threadKeyA01, a6p);
        C33796Fvr c33796Fvr = a6p.A07;
        C24750yX.A0G(fbUserSession, 0);
        C58462jc c58462jcA00 = A00(latLng);
        C64Z c64zA01 = I8V.A01("MessageLocation");
        c64zA01.setTree("coordinates", (Tree) c58462jcA00);
        c64zA01.A0A("is_current_location", false);
        Tree result = c64zA01.getResult(I8V.class, 2050259240);
        String strA0k = AbstractC93744aC.A0k(c33796Fvr.A00, 2132030543);
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setTree("target", result);
        c64zA00.setString("title", strA0k);
        A01(interfaceC36416HRw, ECL.A04(c64zA00, c5qfA04, C6GL.A0b));
    }

    @Override // p000X.InterfaceC44516Kxy
    public void D7F(InterfaceC36416HRw interfaceC36416HRw, Place place, String str) {
        com.facebook.locationsharing.core.models.Location location = place.A00;
        A6P a6p = (A6P) this.A02.get();
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKeyA01 = C8A2.A01(str);
        String str2 = place.A01;
        String str3 = place.A02;
        Double dValueOf = Double.valueOf(location.A00);
        Double dValueOf2 = Double.valueOf(location.A01);
        C5QF c5qfA04 = A6P.A04(fbUserSession, threadKeyA01, a6p);
        C24750yX.A0G(fbUserSession, 0);
        Object obj = HTY.A01;
        Tree treeA0C = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "Page", -1594397932), "id", str2, -1594397932);
        C58462jc c58462jcA00 = A00((dValueOf == null || dValueOf2 == null) ? null : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue()));
        C64Z c64zA01 = I8V.A01("MessageLocation");
        c64zA01.setTree("place", treeA0C);
        c64zA01.setTree("coordinates", (Tree) c58462jcA00);
        Tree result = c64zA01.getResult(I8V.class, 2050259240);
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setTree("target", result);
        c64zA00.setString("title", str3);
        A01(interfaceC36416HRw, ECL.A04(c64zA00, c5qfA04, C6GL.A0b));
    }
}
