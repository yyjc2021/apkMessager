package p000X;

import android.net.Uri;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;

/* loaded from: classes9.dex */
public final class OFK implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteJSBridgeProxy$evaluateJS$2";
    public final /* synthetic */ BrowserLiteJSBridgeProxy A00;
    public final /* synthetic */ MXV A01;
    public final /* synthetic */ BrowserLiteJSBridgeCall A02;
    public final /* synthetic */ LVK A03;
    public final /* synthetic */ String A04;

    public OFK(BrowserLiteJSBridgeProxy browserLiteJSBridgeProxy, MXV mxv, BrowserLiteJSBridgeCall browserLiteJSBridgeCall, LVK lvk, String str) {
        this.A00 = browserLiteJSBridgeProxy;
        this.A03 = lvk;
        this.A02 = browserLiteJSBridgeCall;
        this.A04 = str;
        this.A01 = mxv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LVK lvk = this.A03;
        BrowserLiteJSBridgeCall browserLiteJSBridgeCall = this.A02;
        if (AbstractC47557MkN.A00.contains(this.A04)) {
            String strA0H = lvk.A0H();
            Uri uriA0D = strA0H != null ? AbstractC44812L6r.A0D(strA0H) : null;
            String str = browserLiteJSBridgeCall.A06;
            Uri uriA0D2 = str != null ? AbstractC44812L6r.A0D(str) : null;
            if (uriA0D != null && uriA0D.getAuthority() != null && uriA0D2 != null && uriA0D2.getAuthority() != null && C24750yX.areEqual(uriA0D.getAuthority(), uriA0D2.getAuthority())) {
                String strA00 = this.A01.A00();
                C24750yX.A0F(strA00);
                C24750yX.A0G(strA00, 0);
                LVK.A02(null, lvk, strA00);
                return;
            }
        }
        NBY.A01.A03("BrowserLiteJSBridgeProxy", "Could not invoke js callback due to domain change", new Object[0]);
    }
}
