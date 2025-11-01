package p000X;

import android.net.Uri;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;

/* loaded from: classes9.dex */
public final class OFJ implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteJSBridgeProxy$evaluateJS$1";
    public final /* synthetic */ BrowserLiteJSBridgeProxy A00;
    public final /* synthetic */ MXV A01;
    public final /* synthetic */ LVK A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFJ(BrowserLiteJSBridgeProxy browserLiteJSBridgeProxy, MXV mxv, LVK lvk, String str, String str2) {
        this.A00 = browserLiteJSBridgeProxy;
        this.A04 = str;
        this.A02 = lvk;
        this.A03 = str2;
        this.A01 = mxv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.A04;
        LVK lvk = this.A02;
        if (AbstractC47557MkN.A00.contains(this.A03)) {
            String strA0H = lvk.A0H();
            Uri uriA0D = strA0H != null ? AbstractC44812L6r.A0D(strA0H) : null;
            Uri uriA0D2 = str != null ? AbstractC44812L6r.A0D(str) : null;
            if (uriA0D != null && uriA0D.getAuthority() != null && uriA0D2 != null && uriA0D2.getAuthority() != null && C24750yX.areEqual(uriA0D.getAuthority(), uriA0D2.getAuthority())) {
                String strA00 = this.A01.A00();
                if (strA00 != null) {
                    LVK.A02(null, lvk, strA00);
                    return;
                }
                return;
            }
        }
        NBY.A01.A03("BrowserLiteJSBridgeProxy", "Could not invoke js callback due to domain change", new Object[0]);
    }
}
