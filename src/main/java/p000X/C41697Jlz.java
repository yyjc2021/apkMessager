package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;

/* renamed from: X.Jlz */
/* loaded from: classes8.dex */
public final class C41697Jlz {
    public Context A00;
    public final C49Y A01;
    public final C0M4 A07 = AbstractC22352AkD.A0J(FbInjector.A00(), 16826);
    public final C0M4 A02 = C271818c.A00(16702);
    public final C0M4 A04 = C271818c.A00(16429);
    public final C0M4 A03 = AbstractC36436HSr.A0X();
    public final C0M4 A05 = AbstractC36437HSs.A0g();
    public final C0M4 A06 = C271818c.A00(16860);

    public C41697Jlz() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (C49Y) C28231Dh.A01(contextA00, 65622);
    }

    public static String A00(GraphQLResult graphQLResult) {
        Object obj;
        String strA0t;
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null || (strA0t = ((HT4) obj).A0t(-1656926038)) == null) {
            return null;
        }
        return strA0t;
    }

    public void A01(FbUserSession fbUserSession, InterfaceC44474KxG interfaceC44474KxG, C1O2 c1o2, String str, String str2, String str3, int i) {
        C0M4 c0m4 = this.A03;
        C18N.A0V(c0m4).markerPoint(238954909, i, "send_set_optin_set_state_mutation_request");
        C0M4 c0m42 = this.A07;
        CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m42.get()).A00();
        String strA0v = AbstractC36438HSt.A0v(c0m42);
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        String strA04 = C36881iW.A04(this.A05);
        String string = carrierAndSimMccMncA00.toString();
        boolean zA03 = ((C59282m8) this.A06.get()).A03();
        C24750yX.A0G(quickPerformanceLoggerA0W, 0);
        quickPerformanceLoggerA0W.markerAnnotate(238954909, i, "carrier_id_before_server_request", strA04);
        quickPerformanceLoggerA0W.markerAnnotate(238954909, i, "network_key_before_server_request", string);
        quickPerformanceLoggerA0W.markerAnnotate(238954909, i, "network_type_before_server_request", strA0v);
        quickPerformanceLoggerA0W.markerAnnotate(238954909, i, "is_unknown_state_before_server_request", zA03);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "optin_flow_type");
        C06T.A00(c06tA0Q, str2, "optin_state");
        CarrierAndSimMccMnc.MccMncPair mccMncPair = carrierAndSimMccMncA00.A00;
        C06T.A00(c06tA0Q, mccMncPair.A00, "carrier_mcc");
        C06T.A00(c06tA0Q, mccMncPair.A01, "carrier_mnc");
        CarrierAndSimMccMnc.MccMncPair mccMncPair2 = carrierAndSimMccMncA00.A01;
        C06T.A00(c06tA0Q, mccMncPair2.A00, "sim_mcc");
        C06T.A00(c06tA0Q, mccMncPair2.A01, "sim_mnc");
        C06T.A00(c06tA0Q, strA0v, "network_interface");
        C06T.A00(c06tA0Q, str3, "entry_point");
        I2M i2m = new I2M();
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) i2m).A00, "input");
        C99824lL c99824lL = new C99824lL(i2m);
        C1E6.A0D(new H8U(i, 3, fbUserSession, this, interfaceC44474KxG, c1o2), AbstractC36439HSu.A0O(fbUserSession, c99824lL).A04(c99824lL));
    }
}
