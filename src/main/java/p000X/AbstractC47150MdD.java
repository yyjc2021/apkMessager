package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* renamed from: X.MdD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47150MdD {
    public static Bitmap A00(Bitmap bitmap, int i) {
        if (i <= 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            AbstractC11090Sv.A00(bitmap);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
            if (bitmap != bitmapCreateBitmap) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            throw th;
        }
    }
}
