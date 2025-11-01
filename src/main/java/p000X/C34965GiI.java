package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.GiI */
/* loaded from: classes7.dex */
public final class C34965GiI implements InterfaceC44515Kxx {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public List A08;
    public Set A09;

    public static void A00(C34965GiI c34965GiI) {
        Iterator it = c34965GiI.A08.iterator();
        while (it.hasNext()) {
            ((InterfaceC36416HRw) it.next()).onSuccess();
        }
        c34965GiI.A08.clear();
        c34965GiI.A09.clear();
    }

    public static void A01(C34965GiI c34965GiI, Throwable th) {
        Iterator it = c34965GiI.A08.iterator();
        while (it.hasNext()) {
            ((HRT) it.next()).onError(th);
        }
        c34965GiI.A08.clear();
        c34965GiI.A09.clear();
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DCn(InterfaceC36417HRx interfaceC36417HRx, Location location, String str, long j) {
        A6P a6p = (A6P) this.A05.get();
        FbUserSession fbUserSession = this.A02;
        android.location.Location location2 = new android.location.Location("gps");
        location2.setLatitude(location.A00);
        location2.setLongitude(location.A01);
        long j2 = location.A04;
        if (j2 != -1) {
            location2.setTime(j2);
        }
        int i = location.A02;
        if (i != -1) {
            location2.setAccuracy(i);
        }
        int i2 = location.A03;
        if (i2 != Integer.MIN_VALUE) {
            location2.setAltitude(i2);
        }
        ThreadKey threadKeyA01 = C8A2.A01(str);
        String strA0z = ECI.A0z(a6p);
        C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKeyA01, a6p, strA0z);
        UserKey userKey = ((User) a6p.A0D.get()).A0n;
        String strA03 = ((C30851Pw) a6p.A0C.get()).A03();
        C18O.A1L(userKey, 0, strA0z);
        Object obj = HTY.A01;
        C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "Coordinate", 1387029381);
        C24750yX.A0C(c64zA0R);
        c64zA0R.A06(com.facebook.location.platform.api.Location.LATITUDE, location2.getLatitude());
        c64zA0R.A06("longitude", location2.getLongitude());
        c64zA0R.A06("altitude_meters", location2.getAltitude());
        c64zA0R.A06("accuracy_meters", location2.getAccuracy());
        c64zA0R.A06("bearing_degrees", location2.getBearing());
        c64zA0R.A06("speed_meters_per_second", location2.getSpeed());
        c64zA0R.setString("timestamp_milliseconds", String.valueOf(location2.getTime()));
        Tree result = c64zA0R.getResult(C58462jc.class, 1387029381);
        long seconds = j != -1 ? TimeUnit.MILLISECONDS.toSeconds(j) : -1L;
        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "User", -1753023504);
        ECF.A1O(treeBuilderJNIA0T, userKey.f3830id);
        Tree result2 = treeBuilderJNIA0T.getResult(C58462jc.class, -1753023504);
        C64Z c64zA01 = I8V.A01("MessageLiveLocation");
        c64zA01.setString("offline_threading_id", strA0z);
        c64zA01.setTree("sender", result2);
        c64zA01.setTree("coordinate", result);
        c64zA01.A08("expiration_time", seconds);
        c64zA01.setString("location_title", "");
        c64zA01.setString("sender_device_id", strA03);
        Tree result3 = c64zA01.getResult(I8V.class, 2050259240);
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setTree("target", result3);
        Message messageA04 = ECL.A04(c64zA00, c5qfA0L, C6GL.A0a);
        C5QQ c5qq = (C5QQ) this.A06.get();
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("live_location_mini_app");
        C5QV c5qv = C5QV.A0K;
        this.A03.get();
        c5qq.A0P(c5qv, messageA04, navigationTriggerA03, "live_location_mini_app", C35571gD.A00(fbUserSession));
        ((Executor) this.A07.get()).execute(new RunnableC36104HEu(interfaceC36417HRx, this, messageA04, str, j));
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DDP(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) {
        Pair pairCreate;
        this.A08.add(interfaceC36416HRw);
        String str = liveLocationSession.A08;
        Set set = this.A09;
        if (set.contains(str)) {
            return;
        }
        if (!liveLocationSession.A0A) {
            C1OB c1obA02 = C1O9.A02(this.A02);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((UserKey) ECF.A1B()).f3830id, "actor_id");
            C06T.A00(c06tA0Q, str, "message_live_location_id");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "CANCELED", "stop_reason");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C1E6.A0C(this.A07, EDM.A00(this, 29), ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31067EgW.class, "MessageLiveLocationUpdateMutation", null, "input", "fbandroid", -1091705937, 192, 171978230L, 171978230L, false, true)), 1645341882290020L));
            set.add(str);
            return;
        }
        C34584Gbv c34584Gbv = new C34584Gbv(this, 2);
        String str2 = liveLocationSession.A08;
        C24750yX.A0G(str2, 0);
        String strPattern = C8A2.A01.pattern();
        C24750yX.A0C(strPattern);
        String[] strArrA1M = AbstractC93764aE.A1M(str2, strPattern, 0);
        if (strArrA1M.length != 2 || (pairCreate = Pair.create(strArrA1M[0], strArrA1M[1])) == null) {
            c34584Gbv.onError(AnonymousClass001.A0L("invalid optimistic session id"));
            return;
        }
        C32878Fds c32878Fds = (C32878Fds) this.A04.get();
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        String str3 = (String) pairCreate.first;
        String str4 = (String) pairCreate.second;
        ThreadKey threadKeyA01 = C8A2.A01(liveLocationSession.A05);
        C35097GkX c35097GkX = new C35097GkX(c34584Gbv, this);
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(str3, 2);
        c32878Fds.A00(context, fbUserSession, c35097GkX, threadKeyA01, str3, str4, true);
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DJA(InterfaceC36416HRw interfaceC36416HRw, Location location, ImmutableList immutableList) {
        C1OB c1obA02 = C1O9.A02(this.A02);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            hashSetA0x.add(C18O.A0g(C8A2.A01(((LiveLocationSession) it.next()).A05)));
        }
        EZI ezi = new EZI(44);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, String.valueOf(location.A04), "timestamp_milliseconds");
        C06T.A00(c06tA0Q, Double.valueOf(location.A00), com.facebook.location.platform.api.Location.LATITUDE);
        C06T.A00(c06tA0Q, Double.valueOf(location.A01), "longitude");
        C06T.A00(c06tA0Q, Double.valueOf(location.A02), "accuracy_meters");
        Double dValueOf = Double.valueOf(0.0d);
        C06T.A00(c06tA0Q, dValueOf, "altitude_meters");
        C06T.A00(c06tA0Q, dValueOf, "altitude_accuracy_meters");
        C06T.A00(c06tA0Q, dValueOf, "bearing_degrees");
        C06T.A00(c06tA0Q, dValueOf, "speed_meters_per_second");
        AbstractC22354AkF.A1B(c06tA0Q, ezi, "location");
        ezi.A0B("thread_ids", ImmutableList.copyOf((Collection) hashSetA0x));
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C1E6.A0C(this.A07, ED8.A00(interfaceC36416HRw, this, 28), ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31068EgX.class, "MessengerViewerLiveLocationUpdateMutation", null, "input", "fbandroid", 534510869, 384, 1337979672L, 1337979672L, false, true)), 1645341882290020L));
    }
}
