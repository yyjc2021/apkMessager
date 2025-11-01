package p000X;

import android.os.Bundle;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.MzX */
/* loaded from: classes9.dex */
public final class C48337MzX {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ BrowserLiteJSBridgeCallback A01;
    public final /* synthetic */ MVW A02;

    public C48337MzX(FbUserSession fbUserSession, BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback, MVW mvw) {
        this.A02 = mvw;
        this.A01 = browserLiteJSBridgeCallback;
        this.A00 = fbUserSession;
    }

    public void A00(Bundle bundle, BrowserLiteJSBridgeCall browserLiteJSBridgeCall, int i) {
        try {
            this.A01.BsY(bundle, browserLiteJSBridgeCall, i);
            MVW mvw = this.A02;
            for (C49150Nha c49150Nha : mvw.A02.A02(ECF.A0A(mvw.A04), browserLiteJSBridgeCall.A01).A08) {
                if (c49150Nha.BRt(browserLiteJSBridgeCall.A01)) {
                    boolean zA1P = AnonymousClass001.A1P(i, AbstractC48424N4m.A00(C0RG.A00));
                    AbstractC62122ri abstractC62122riA00 = C49150Nha.A00(browserLiteJSBridgeCall.A01, c49150Nha, "browser_extensions_native_bridge_result");
                    if (abstractC62122riA00 != null) {
                        abstractC62122riA00.A09("api_endpoint", browserLiteJSBridgeCall.A05);
                        abstractC62122riA00.A07(TraceFieldType.ErrorCode, i);
                        abstractC62122riA00.A0A("callback_result", zA1P);
                        Bundle bundle2 = browserLiteJSBridgeCall.A02;
                        abstractC62122riA00.A09("call_param", bundle2 == null ? null : bundle2.toString());
                        abstractC62122riA00.A03();
                    }
                }
            }
        } catch (RemoteException e) {
            C18N.A0I(this.A02.A03).DBI("BrowserExtensionsJSBridge", StringFormatUtil.formatStrLocaleSafe("Exception %s when handling call %s", e.toString(), browserLiteJSBridgeCall.A05));
        }
    }
}
