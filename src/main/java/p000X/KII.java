package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.common.ZeroToken;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KII implements InterfaceC879347t {

    /* renamed from: $t */
    public final int f2431$t;
    public final Object A00;
    public final Object A01;

    public KII(Object obj, Object obj2, int i) {
        this.f2431$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
        switch (this.f2431$t) {
            case 0:
                H8U h8u = (H8U) this.A00;
                C41697Jlz c41697Jlz = (C41697Jlz) h8u.A01;
                AbstractC36440HSv.A13(c41697Jlz.A02, this);
                C18N.A0V(c41697Jlz.A03).markerPoint(238954909, h8u.A00, "token_fetch_failed", th.getMessage());
                ((InterfaceC44474KxG) h8u.A03).onFailure(th);
                break;
            case 1:
                if (c1o2 == C1O2.NORMAL) {
                    AbstractC36440HSv.A13(((C41622Jkc) this.A00).A01, this);
                    ((InterfaceC44542KyO) this.A01).onFailure(th);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        String str3;
        QuickPerformanceLogger quickPerformanceLoggerA0V2;
        InterfaceC44542KyO interfaceC44542KyO;
        int i;
        String str4;
        switch (this.f2431$t) {
            case 0:
                H8U h8u = (H8U) this.A00;
                C41697Jlz c41697Jlz = (C41697Jlz) h8u.A01;
                C0M4 c0m4 = c41697Jlz.A03;
                QuickPerformanceLogger quickPerformanceLoggerA0V3 = C18N.A0V(c0m4);
                int i2 = h8u.A00;
                quickPerformanceLoggerA0V3.markerPoint(238954909, i2, "success_in_fetch_token_listener");
                AbstractC36440HSv.A13(c41697Jlz.A02, this);
                InterfaceC44474KxG interfaceC44474KxG = (InterfaceC44474KxG) h8u.A03;
                GraphQLResult graphQLResult = (GraphQLResult) this.A01;
                interfaceC44474KxG.onSuccess(C41697Jlz.A00(graphQLResult));
                ((ScheduledExecutorService) c41697Jlz.A04.get()).schedule(new KTY(c41697Jlz), 3L, TimeUnit.SECONDS);
                String strA00 = C41697Jlz.A00(graphQLResult);
                if (strA00 == null ? false : strA00.equals("in")) {
                    boolean zEquals = c1o2.toString().equals("DIALTONE");
                    quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                    if (zEquals) {
                        quickPerformanceLoggerA0V.markerPoint(238954909, i2, "dialtone_token_fetched_succesfully");
                        C18N.A0V(c0m4).markerEnd(238954909, i2, (short) 2);
                        break;
                    } else {
                        str3 = "wrong_token_fetched";
                    }
                } else {
                    quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                    str3 = "success_fetch_token_not_optin";
                }
                quickPerformanceLoggerA0V.markerPoint(238954909, i2, str3);
                C18N.A0V(c0m4).markerEnd(238954909, i2, (short) 3);
                break;
            case 1:
                if (c1o2 == C1O2.NORMAL) {
                    C41622Jkc c41622Jkc = (C41622Jkc) this.A00;
                    AbstractC36440HSv.A13(c41622Jkc.A01, this);
                    if (!zeroToken.equals(ZeroToken.A0N)) {
                        boolean zContains = zeroToken.A08.contains("optin_group_interstitial");
                        quickPerformanceLoggerA0V2 = C18N.A0V(c41622Jkc.A02);
                        interfaceC44542KyO = (InterfaceC44542KyO) this.A01;
                        i = ((C42706KIa) interfaceC44542KyO).A00;
                        if (!zContains) {
                            quickPerformanceLoggerA0V2.markerPoint(238954909, i, "on_optin_callback_success_feaure_missing");
                            interfaceC44542KyO.onCancel();
                            break;
                        } else {
                            str4 = "on_optin_callback_success_feaure_exists";
                        }
                    } else {
                        quickPerformanceLoggerA0V2 = C18N.A0V(c41622Jkc.A02);
                        interfaceC44542KyO = (InterfaceC44542KyO) this.A01;
                        i = ((C42706KIa) interfaceC44542KyO).A00;
                        str4 = "on_ca_cached_token";
                    }
                    quickPerformanceLoggerA0V2.markerPoint(238954909, i, str4);
                    interfaceC44542KyO.onSuccess();
                    break;
                }
                break;
        }
    }
}
