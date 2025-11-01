package p000X;

import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.secure.securewebview.SecureWebView;

/* renamed from: X.Mzf */
/* loaded from: classes9.dex */
public final class C48343Mzf {
    public Context A00;
    public SecureWebView A01;
    public final /* synthetic */ MsplitContactExportWebviewLauncher A02;

    public C48343Mzf(Context context, MsplitContactExportWebviewLauncher msplitContactExportWebviewLauncher, SecureWebView secureWebView) {
        this.A02 = msplitContactExportWebviewLauncher;
        this.A01 = secureWebView;
        this.A00 = context;
    }

    @JavascriptInterface
    public final void onSharesheetOpen(String str, String str2) {
        if (!this.A01.A08(str)) {
            str2 = "invalid token";
        }
        C06I c06iA0q = AbstractC22359AkK.A0q();
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("android.intent.action.SEND");
        intentA03.putExtra("android.intent.extra.TEXT", str2);
        intentA03.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intentA03, null);
        C24750yX.A0C(intentCreateChooser);
        c06iA0q.A01().A0B(this.A00, intentCreateChooser);
    }
}
