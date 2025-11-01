package p000X;

import android.content.Context;
import android.webkit.WebSettings;

/* loaded from: classes9.dex */
public final class O7V implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteIntentServiceHelperSelector$1";
    public final /* synthetic */ C48336MzW A00;

    public O7V(C48336MzW c48336MzW) {
        this.A00 = c48336MzW;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1BN.A0B();
        Context context = this.A00.A00;
        if (N4N.A01(context)) {
            C0CT.A01(1L, "warmupWebView", 1003748109);
            try {
                WebSettings.getDefaultUserAgent(context);
            } catch (Exception unused) {
            }
            try {
                C49101NgX.A00();
            } catch (Exception unused2) {
            }
            C0CT.A00(1L, 742473655);
        }
    }
}
