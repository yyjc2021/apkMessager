package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class RTQ implements Runnable {
    public static final String __redex_internal_original_name = "OneCameraController$takePhotoFromPreview$captureCallback$1$onCaptureReady$processPhotoRunnable$1";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ InterfaceC55791Rph A01;
    public final /* synthetic */ boolean A02;

    public RTQ(Bitmap bitmap, InterfaceC55791Rph interfaceC55791Rph, boolean z) {
        this.A00 = bitmap;
        this.A02 = z;
        this.A01 = interfaceC55791Rph;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapA00;
        Bitmap bitmap = this.A00;
        if (this.A02 && (bitmapA00 = AbstractC53946Qjc.A00(bitmap, null, 0, true)) != null && !bitmapA00.equals(bitmap)) {
            bitmap.recycle();
            bitmap = bitmapA00;
        }
        C54138Qq1.A01(bitmap, this.A01, null, null);
    }
}
