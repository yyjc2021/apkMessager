package p000X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.N3p */
/* loaded from: classes9.dex */
public final class C48409N3p {
    public final C273418w A00 = AbstractC22354AkF.A0B();

    public final void A00(long j, String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        userFlowLoggerA0O.flowMarkPoint(AbstractC44815L6u.A05(userFlowLoggerA0O, j), str);
    }

    public final void A01(long j, String str) {
        C24750yX.A0G(str, 1);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        userFlowLoggerA0O.flowMarkPoint(AbstractC44815L6u.A05(userFlowLoggerA0O, j), AbstractC10760Rg.A0Z("navigate_to_", str));
    }

    public final void A02(long j, String str) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        userFlowLoggerA0O.flowEndCancel(AbstractC44815L6u.A05(userFlowLoggerA0O, j), str);
    }

    public final void A03(long j, String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        userFlowLoggerA0O.flowAnnotate(AbstractC44815L6u.A05(userFlowLoggerA0O, j), str, str2);
    }

    public final void A04(long j, String str, String str2) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        userFlowLoggerA0O.flowEndFail(AbstractC44815L6u.A05(userFlowLoggerA0O, j), str, str2);
    }

    public final void A05(FN1 fn1, String str, String str2, long j) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
        long jA05 = AbstractC44815L6u.A05(userFlowLoggerA0O, j);
        userFlowLoggerA0O.flowStartIfNotOngoing(jA05, new UserFlowConfig("bug_report_flow", false));
        userFlowLoggerA0O.flowAnnotate(jA05, "client_server_join_key", str);
        userFlowLoggerA0O.flowAnnotate(jA05, Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
        userFlowLoggerA0O.flowAnnotate(jA05, "endpoint", str2);
    }
}
