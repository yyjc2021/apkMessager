package p000X;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.IsomorphicObjectBoundaryInterface;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import redex.C$StoreFenceHelper;

/* renamed from: X.OJr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50275OJr implements WebMessageListenerBoundaryInterface {
    public InterfaceC50425OSd A00;

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        String data;
        MXU mxu;
        int i;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) N6n.A00(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        int length = ports.length;
        C47639Mli[] c47639MliArr = new C47639Mli[length];
        for (int i2 = 0; i2 < length; i2++) {
            InvocationHandler invocationHandler3 = ports[i2];
            C47639Mli c47639Mli = new C47639Mli();
            c47639Mli.A00 = (WebMessagePortBoundaryInterface) N6n.A00(WebMessagePortBoundaryInterface.class, invocationHandler3);
            c47639MliArr[i2] = c47639Mli;
        }
        if (NC9.A0n.A01()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) N6n.A00(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                i = 1;
                if (type == 1) {
                    byte[] asArrayBuffer = webMessagePayloadBoundaryInterface.getAsArrayBuffer();
                    mxu = new MXU();
                    asArrayBuffer.getClass();
                    mxu.A02 = asArrayBuffer;
                    mxu.A01 = null;
                    mxu.A03 = c47639MliArr;
                    mxu.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    IsomorphicObjectBoundaryInterface isomorphicObjectBoundaryInterface = (IsomorphicObjectBoundaryInterface) N6n.A00(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    this.A00.CLQ(uri, mxu, (JKA) isomorphicObjectBoundaryInterface.getOrCreatePeer(new CallableC36721Hc9(isomorphicObjectBoundaryInterface, 0)));
                }
                return;
            }
            data = webMessagePayloadBoundaryInterface.getAsString();
        } else {
            data = webMessageBoundaryInterface.getData();
        }
        mxu = new MXU();
        mxu.A01 = data;
        mxu.A02 = null;
        mxu.A03 = c47639MliArr;
        i = 0;
        mxu.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        IsomorphicObjectBoundaryInterface isomorphicObjectBoundaryInterface2 = (IsomorphicObjectBoundaryInterface) N6n.A00(JsReplyProxyBoundaryInterface.class, invocationHandler2);
        this.A00.CLQ(uri, mxu, (JKA) isomorphicObjectBoundaryInterface2.getOrCreatePeer(new CallableC36721Hc9(isomorphicObjectBoundaryInterface2, 0)));
    }
}
