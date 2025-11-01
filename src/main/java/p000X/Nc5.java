package p000X;

import android.window.OnBackInvokedCallback;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;

/* loaded from: classes9.dex */
public final class Nc5 implements OnBackInvokedCallback {
    public final /* synthetic */ QuicksilverWebViewActivity A00;

    public Nc5(QuicksilverWebViewActivity quicksilverWebViewActivity) {
        this.A00 = quicksilverWebViewActivity;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.A00.onBackPressed();
    }
}
