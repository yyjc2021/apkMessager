package p000X;

import android.graphics.Bitmap;
import com.facebook.msys.mci.PSNRCalculator;

/* renamed from: X.Qk8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53971Qk8 {
    public static final C53695QXe A02 = new C53695QXe();
    public final C70403Kv A00;
    public final QLI A01;

    static {
        C1US.A00();
    }

    public C53971Qk8(C70403Kv c70403Kv, QLI qli) {
        this.A01 = qli;
        this.A00 = c70403Kv;
    }

    public static final void A00(C53971Qk8 c53971Qk8, IllegalArgumentException illegalArgumentException, String str, int i, int i2, int i3, int i4) {
        C70403Kv c70403Kv = c53971Qk8.A00;
        if (c70403Kv != null) {
            C70403Kv.A00(c70403Kv, new C43392Kee(c70403Kv, illegalArgumentException, str, i, i2, i3, i4));
        }
    }

    public static final double[] A01(Bitmap bitmap, Bitmap bitmap2, C53971Qk8 c53971Qk8) {
        if (bitmap == null || bitmap2 == null) {
            return new double[]{-1.0d, -1.0d, -1.0d};
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            AbstractC11090Sv.A00(bitmap2);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, width, height, true);
            PSNRCalculator pSNRCalculator = PSNRCalculator.$redex_init_class;
            double[] dArrComputePSNRNative = bitmapCreateScaledBitmap == null ? new double[]{-1.0d, -1.0d, -1.0d} : PSNRCalculator.computePSNRNative(bitmap, bitmapCreateScaledBitmap);
            return dArrComputePSNRNative == null ? new double[]{-1.0d, -1.0d, -1.0d} : dArrComputePSNRNative;
        } catch (IllegalArgumentException e) {
            C70403Kv c70403Kv = c53971Qk8.A00;
            if (c70403Kv != null) {
                C70403Kv.A00(c70403Kv, new C43381KeT(c70403Kv, width, e, height, 0));
            }
            throw e;
        }
    }
}
