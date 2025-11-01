package p000X;

import com.facebook.zero.protocol.params.FetchZeroInterstitialContentParams;
import com.facebook.zero.protocol.results.FetchZeroInterstitialContentResult;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.48g */
/* loaded from: classes3.dex */
public final class C880448g extends C79M implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchZeroInterstitialContentMethod";
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C880448g() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        FetchZeroInterstitialContentParams fetchZeroInterstitialContentParams = (FetchZeroInterstitialContentParams) obj;
        ArrayList arrayListA01 = C79M.A01(fetchZeroInterstitialContentParams);
        arrayListA01.add(new BasicNameValuePair("screen_scale", fetchZeroInterstitialContentParams.A01));
        arrayListA01.add(new BasicNameValuePair("step", fetchZeroInterstitialContentParams.A02));
        arrayListA01.add(new BasicNameValuePair("action", fetchZeroInterstitialContentParams.A00));
        arrayListA01.toString();
        return new C864740u(C0RG.A01, "zeroInterstitialContent", "POST", "mobile_zero_interstitial_content", arrayListA01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C47P c47p = this.A00;
        return c47p.A0L(new C4Qu(c47p, abstractC38141kxA01), c47p._typeFactory.A0A(FetchZeroInterstitialContentResult.class));
    }
}
