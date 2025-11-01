package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class RVF implements Runnable {
    public static final String __redex_internal_original_name = "CaptureProcessingCoordinator$9";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Bitmap A01;
    public final /* synthetic */ C54352R1z A02;
    public final /* synthetic */ Exception A03;
    public final /* synthetic */ boolean A04;

    public RVF(Bitmap bitmap, C54352R1z c54352R1z, Exception exc, int i, boolean z) {
        this.A02 = c54352R1z;
        this.A00 = i;
        this.A01 = bitmap;
        this.A03 = exc;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54352R1z c54352R1z = this.A02;
        InterfaceC55788Rpe interfaceC55788Rpe = c54352R1z.A04.A02;
        if (interfaceC55788Rpe != null) {
            if (this.A00 == 0) {
                interfaceC55788Rpe.CJo(this.A01);
            } else {
                interfaceC55788Rpe.C3S(this.A03);
            }
        }
        if (this.A04) {
            C54352R1z.A01(c54352R1z);
        }
    }
}
