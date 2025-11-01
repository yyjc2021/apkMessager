package p000X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class RVG implements Runnable {
    public static final String __redex_internal_original_name = "TexturePreviewOutputController$getPreviewBitmapAsync$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Handler A02;
    public final /* synthetic */ Surface A03;
    public final /* synthetic */ R2P A04;

    public RVG(Handler handler, Surface surface, R2P r2p, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = surface;
        this.A02 = handler;
        this.A04 = r2p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.A01, this.A00, Bitmap.Config.ARGB_8888);
            C24750yX.A0C(bitmapCreateBitmap);
            PixelCopy.request(this.A03, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC54149QxB(bitmapCreateBitmap, this.A04, 2), this.A02);
        } catch (Throwable th) {
            this.A02.post(new RQD(this.A04, th));
        }
    }
}
