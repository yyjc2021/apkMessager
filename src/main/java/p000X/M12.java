package p000X;

import android.content.Context;
import android.webkit.JsResult;
import android.webkit.WebView;

/* loaded from: classes9.dex */
public final class M12 extends C21480rj {
    public Context A00;
    public C273418w A01;

    @Override // p000X.C21480rj
    public boolean A01(WebView webView, String str, String str2, JsResult jsResult) {
        C24750yX.A0J(str2, jsResult);
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A01)).A04(this.A00);
        c23061AwOA04.A0J(str2);
        c23061AwOA04.A09(DialogInterfaceOnClickListenerC48749NQv.A01(jsResult, 22));
        c23061AwOA04.A08(DialogInterfaceOnClickListenerC48749NQv.A01(jsResult, 23));
        AbstractC22355AkG.A17(c23061AwOA04);
        return true;
    }
}
