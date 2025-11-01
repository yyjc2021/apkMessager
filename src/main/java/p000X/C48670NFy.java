package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.NFy */
/* loaded from: classes9.dex */
public final class C48670NFy {
    public final C273418w A02 = C273318u.A00(132459);
    public final C273418w A00 = C273318u.A00(132457);
    public final C273418w A01 = C273318u.A00(132458);

    public static final int A00(String str) {
        if (str.length() > 0) {
            return (int) (Long.parseLong(str) % 1000000);
        }
        throw AbstractC10760Rg.A04("Invalid Bugreport ID: ", str);
    }

    public final void A01(String str, String str2, boolean z) {
        int iA00 = A00(str);
        if (z) {
            C46216Lu1 c46216Lu1 = (C46216Lu1) C273418w.A0D(this.A00);
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46216Lu1.A00);
            userFlowLoggerA0O.flowEndSuccess(L7G.A00(c46216Lu1, userFlowLoggerA0O, iA00));
            return;
        }
        if (str2 != null) {
            C46216Lu1 c46216Lu12 = (C46216Lu1) C273418w.A0D(this.A00);
            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c46216Lu12.A00);
            userFlowLoggerA0O2.flowAnnotate(L7G.A00(c46216Lu12, userFlowLoggerA0O2, iA00), "fail_reason", str2);
        }
        C46216Lu1 c46216Lu13 = (C46216Lu1) C273418w.A0D(this.A00);
        String strValueOf = String.valueOf(str2);
        C24750yX.A0G(strValueOf, 1);
        UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(c46216Lu13.A00);
        userFlowLoggerA0O3.flowEndFail(L7G.A00(c46216Lu13, userFlowLoggerA0O3, iA00), strValueOf, null);
    }

    public final void A02(boolean z, String str, String str2) {
        int iA00 = A00(str);
        if (z) {
            C46218Lu3 c46218Lu3 = (C46218Lu3) C273418w.A0D(this.A02);
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46218Lu3.A00);
            userFlowLoggerA0O.flowEndSuccess(L7G.A00(c46218Lu3, userFlowLoggerA0O, iA00));
            return;
        }
        if (str2 != null) {
            C46218Lu3 c46218Lu32 = (C46218Lu3) C273418w.A0D(this.A02);
            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c46218Lu32.A00);
            userFlowLoggerA0O2.flowAnnotate(L7G.A00(c46218Lu32, userFlowLoggerA0O2, iA00), "fail_reason", str2);
        }
        C46218Lu3 c46218Lu33 = (C46218Lu3) C273418w.A0D(this.A02);
        String strValueOf = String.valueOf(str2);
        C24750yX.A0G(strValueOf, 1);
        UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(c46218Lu33.A00);
        userFlowLoggerA0O3.flowEndFail(L7G.A00(c46218Lu33, userFlowLoggerA0O3, iA00), strValueOf, null);
    }
}
