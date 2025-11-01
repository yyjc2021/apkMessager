package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;

/* renamed from: X.Qjc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53946Qjc {
    public static Bitmap A00(Bitmap bitmap, C53992Qki c53992Qki, int i, boolean z) {
        int i2;
        int i3;
        Bitmap bitmapCreateBitmap;
        if (A03()) {
            throw AnonymousClass001.A0T("Method processBitmap must be invoked on a background thread");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        C53992Qki c53992QkiA01 = c53992Qki == null ? null : AbstractC53610QSu.A01(new C53992Qki(width, height), c53992Qki);
        if (!z && c53992QkiA01 == null && i == 0) {
            return bitmap;
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        if (c53992QkiA01 != null) {
            i2 = c53992QkiA01.A02;
            i3 = c53992QkiA01.A01;
        } else {
            i2 = width;
            i3 = height;
        }
        if (i != 0) {
            matrixA0T.postRotate(i);
        }
        if (z) {
            matrixA0T.preScale(-1.0f, 1.0f);
        }
        int i4 = (width - i2) / 2;
        int i5 = (height - i3) / 2;
        try {
            AbstractC11090Sv.A00(bitmap);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i4, i5, i2, i3, matrixA0T, false);
        } catch (Throwable unused) {
            bitmapCreateBitmap = null;
        }
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap A01(C53992Qki c53992Qki, C53992Qki c53992Qki2, byte[] bArr, boolean z) {
        Bitmap bitmapDecodeByteArray;
        int i;
        if (A03()) {
            throw AnonymousClass001.A0T("Method generateBitmap must be invoked on a background thread");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        int length = bArr.length;
        BitmapFactory.decodeByteArray(bArr, 0, length, options);
        C53992Qki c53992Qki3 = new C53992Qki(options.outWidth, options.outHeight);
        if (c53992Qki == null) {
            c53992Qki = c53992Qki3;
        }
        int i2 = c53992Qki.A02;
        int i3 = c53992Qki.A01;
        int i4 = c53992Qki3.A02;
        int i5 = c53992Qki3.A01;
        if (!C18O.A1S((i4 - i5) * (i2 - i3))) {
            i2 = i3;
            i3 = i2;
        }
        int i6 = i4;
        while (i6 / 2 >= i2 && i5 / 2 >= i3) {
            i6 /= 2;
            i5 /= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i4 / i6;
        options2.inJustDecodeBounds = false;
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        } catch (Throwable unused) {
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        int iA00 = AbstractC53799QbV.A00(bArr);
        if (z) {
            i = 90;
            if (iA00 == 90) {
                i = 270;
            } else if (iA00 != 270) {
                i = iA00;
            }
        }
        return A00(bitmapDecodeByteArray, c53992Qki2, i, z);
    }

    public static IOException A02(Bitmap bitmap, File file) {
        if (A03()) {
            throw AnonymousClass001.A0T("Method processBitmapToBitmapFile must be invoked on a background thread");
        }
        IOException e = null;
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(AbstractC44810L6p.A0b(file));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, bufferedOutputStream);
                bufferedOutputStream.flush();
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                    throw th;
                } catch (IOException unused) {
                    throw th;
                }
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException unused2) {
            }
            return e;
        } catch (IOException e3) {
            return e3;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean A03() {
        return AbstractC36437HSs.A15() == Thread.currentThread();
    }
}
