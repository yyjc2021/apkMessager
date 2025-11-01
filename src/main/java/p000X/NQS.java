package p000X;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;

/* loaded from: classes9.dex */
public final class NQS implements DialogInterface.OnCancelListener {
    public final /* synthetic */ GeolocationPermissions.Callback A00;
    public final /* synthetic */ BrowserLiteWebChromeClient A01;
    public final /* synthetic */ String A02;

    public NQS(GeolocationPermissions.Callback callback, BrowserLiteWebChromeClient browserLiteWebChromeClient, String str) {
        this.A01 = browserLiteWebChromeClient;
        this.A00 = callback;
        this.A02 = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.A00.invoke(this.A02, false, false);
    }
}
