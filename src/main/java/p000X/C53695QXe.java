package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.QXe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53695QXe {
    public static final int A00(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(i, i2);
        int i5 = z ? 4032 : 1080;
        if (i3 >= 100) {
            i3 = 85;
        }
        if (i4 >= 100) {
            i4 = 45;
        }
        if (iMax <= 320) {
            return i3;
        }
        if (iMax >= i5) {
            return i4;
        }
        double d = ((i4 - i3) / (i5 - 320)) * (iMax - i5);
        double d2 = i4;
        return (int) Math.max(Math.min(d + d2, i3), d2);
    }

    public final Bitmap A01(Bitmap bitmap, C70403Kv c70403Kv, int i) {
        int i2 = i % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        if (i2 == 0) {
            return bitmap;
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.postRotate(i2);
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            AbstractC11090Sv.A00(bitmap);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrixA0T, true);
            C24750yX.A0C(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } catch (IllegalArgumentException e) {
            if (c70403Kv != null) {
                C70403Kv.A00(c70403Kv, new C22371AkX(44, e, c70403Kv));
            }
            throw e;
        }
    }
}
