package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.interstitial.logging.LogInterstitialParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np7 */
/* loaded from: classes9.dex */
public final class C49486Np7 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "LogInterstitialMethod";
    public final C273418w A00 = C273518x.A00(98421);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        LogInterstitialParams logInterstitialParams = (LogInterstitialParams) obj;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(logInterstitialParams);
        arrayListA19.add(new BasicNameValuePair("format", "json"));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("me/interstitials/%s", logInterstitialParams.A02);
        arrayListA19.add(new BasicNameValuePair("log_event", AbstractC57474So7.A00(logInterstitialParams.A01)));
        arrayListA19.add(new BasicNameValuePair("log_data", ((C47P) C273418w.A0D(this.A00)).A0T(logInterstitialParams.A00)));
        return new C864740u(C0RG.A01, __redex_internal_original_name, "POST", strLocaleSafe, arrayListA19);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        return C0Es.A00;
    }
}
