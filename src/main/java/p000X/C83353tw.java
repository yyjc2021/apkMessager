package p000X;

import android.net.Uri;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3tw */
/* loaded from: classes3.dex */
public final class C83353tw {
    public static final Uri A01 = C0C4.A04("https://web.facebook.com");
    public final C0M4 A00 = new C271818c(114698);

    @NeverInline
    public C83353tw() {
    }

    public static void A00(Uri.Builder builder, String str) {
        if (AbstractC29281Ij.A0A(str)) {
            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66264);
            if (viewerContext == null) {
                return;
            } else {
                str = viewerContext.mAuthToken;
            }
        }
        builder.appendQueryParameter("access_token", str);
    }

    public Uri.Builder A01(String str) {
        Uri.Builder builderAqX = ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AqX();
        builderAqX.appendEncodedPath("messaging_get_attachment");
        builderAqX.appendQueryParameter("method", "POST");
        builderAqX.appendQueryParameter("redirect", "true");
        A00(builderAqX, str);
        return builderAqX;
    }
}
