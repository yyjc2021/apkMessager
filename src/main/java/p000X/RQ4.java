package p000X;

import android.graphics.Bitmap;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class RQ4 implements Runnable {
    public static final String __redex_internal_original_name = "CaptureProcessingCoordinator$14";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ C54352R1z A01;

    public RQ4(Bitmap bitmap, C54352R1z c54352R1z) {
        this.A01 = c54352R1z;
        this.A00 = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Bitmap bitmap = this.A00;
            if (bitmap != null) {
                bitmap.isRecycled();
            } else if (this.A01.A0H != null) {
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            }
            C54352R1z.A03(this.A01, C51784P2p.A01("Bitmap was recycled before saving."));
        } catch (IOException e) {
            C54352R1z.A03(this.A01, e);
        }
    }
}
