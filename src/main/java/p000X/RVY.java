package p000X;

import android.graphics.Bitmap;
import android.os.Handler;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class RVY implements Runnable {
    public static final String __redex_internal_original_name = "CaptureProcessingCoordinator$10";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Bitmap A01;
    public final /* synthetic */ C54352R1z A02;
    public final /* synthetic */ Exception A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public RVY(Bitmap bitmap, C54352R1z c54352R1z, Exception exc, int i, boolean z, boolean z2) {
        this.A02 = c54352R1z;
        this.A01 = bitmap;
        this.A00 = i;
        this.A03 = exc;
        this.A04 = z;
        this.A05 = z2;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        C54352R1z c54352R1z = this.A02;
        C52765Pt0 c52765Pt0 = c54352R1z.A05;
        if (c52765Pt0.A02) {
            Handler handler = c54352R1z.A02;
            handler.removeCallbacks(c54352R1z.A0C);
            handler.removeCallbacks(c54352R1z.A0D);
            C8DP c8dp = c54352R1z.A08.A00.A00.A0b;
            if (c8dp != null) {
                C8DP.A00(c8dp, true, 27);
            }
        }
        Bitmap bitmap = this.A01;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        }
        InterfaceC55788Rpe interfaceC55788Rpe = c54352R1z.A04.A02;
        if (interfaceC55788Rpe != null) {
            if (this.A00 == 0) {
                interfaceC55788Rpe.CJo(bitmap);
            } else {
                interfaceC55788Rpe.C3S(this.A03);
            }
        }
        if (this.A04) {
            if (!this.A05) {
                C54352R1z.A02(c54352R1z);
            } else if (c52765Pt0.A00 != C0RG.A00) {
                C54352R1z.A03(c54352R1z, C51784P2p.A01("Could not save bitmap file."));
            } else {
                C54352R1z.A01(c54352R1z);
            }
        }
    }
}
