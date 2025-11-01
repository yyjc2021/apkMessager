package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.params.HttpClientParams;

/* loaded from: classes9.dex */
public final class N6U {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, N35 n35) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        try {
            C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
            HttpGet httpGet = new HttpGet(n35.A02);
            HttpClientParams.setRedirecting(httpGet.getParams(), false);
            C2q2 c2q2A00 = AbstractC85523yc.A00(n35.A01, OJp.A00, httpGet);
            c2q2A00.A07 = RequestPriority.INTERACTIVE;
            c2q2A00.A00 = n35.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            C85723yy c85723yyA00 = c60192oE.A00(c2q2A00.A00());
            C1E6.A0E(new C49916O4b(c42811uKA0u, n35), c85723yyA00.A02, AbstractC93734aB.A1F(16413));
            c42811uKA0u.BUr(new C187128rE(49, n35, c85723yyA00));
        } catch (Exception e) {
            C18960nH.A0N("Zero_ZeroBalanceDetectionFb4AHttpRequest", "exception while pinging URL: %s", n35.A02, e);
            c42811uKA0u.resumeWith(AbstractC22352AkD.A0u(e));
        }
        return c42811uKA0u.A0F();
    }
}
