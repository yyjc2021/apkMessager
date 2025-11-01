package p000X;

import android.graphics.Bitmap;
import android.webkit.WebChromeClient;

/* loaded from: classes9.dex */
public final class LJ7 extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }
}
