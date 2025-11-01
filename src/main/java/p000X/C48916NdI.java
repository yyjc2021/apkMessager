package p000X;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: X.NdI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48916NdI implements InterfaceC50547OXy {
    public WebViewProviderFactoryBoundaryInterface A00;

    @Override // p000X.InterfaceC50547OXy
    public WebViewProviderBoundaryInterface AMH(WebView webView) {
        return (WebViewProviderBoundaryInterface) N6n.A00(WebViewProviderBoundaryInterface.class, this.A00.createWebView(webView));
    }

    @Override // p000X.InterfaceC50547OXy
    public StaticsBoundaryInterface BFU() {
        return (StaticsBoundaryInterface) N6n.A00(StaticsBoundaryInterface.class, this.A00.getStatics());
    }

    @Override // p000X.InterfaceC50547OXy
    public String[] BOX() {
        return this.A00.getSupportedFeatures();
    }

    @Override // p000X.InterfaceC50547OXy
    public WebkitToCompatConverterBoundaryInterface BOY() {
        return (WebkitToCompatConverterBoundaryInterface) N6n.A00(WebkitToCompatConverterBoundaryInterface.class, this.A00.getWebkitToCompatConverter());
    }
}
