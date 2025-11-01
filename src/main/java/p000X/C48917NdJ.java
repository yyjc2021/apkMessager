package p000X;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: X.NdJ */
/* loaded from: classes9.dex */
public final class C48917NdJ implements InterfaceC50547OXy {
    public static final String[] A00 = new String[0];

    @Override // p000X.InterfaceC50547OXy
    public WebViewProviderBoundaryInterface AMH(WebView webView) {
        throw AnonymousClass001.A0q("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000X.InterfaceC50547OXy
    public StaticsBoundaryInterface BFU() {
        throw AnonymousClass001.A0q("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000X.InterfaceC50547OXy
    public String[] BOX() {
        return A00;
    }

    @Override // p000X.InterfaceC50547OXy
    public WebkitToCompatConverterBoundaryInterface BOY() {
        throw AnonymousClass001.A0q("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
