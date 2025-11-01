package p000X;

import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient$2;

/* loaded from: classes11.dex */
public final class TvR implements Runnable {
    public static final String __redex_internal_original_name = "CustomTabsClient$2$5";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ Bundle A01;
    public final /* synthetic */ CustomTabsClient$2 A02;

    public TvR(Uri uri, Bundle bundle, CustomTabsClient$2 customTabsClient$2) {
        this.A02 = customTabsClient$2;
        this.A00 = uri;
        this.A01 = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
    }
}
