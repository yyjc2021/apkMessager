package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: X.RXq */
/* loaded from: classes10.dex */
public final class CallableC55028RXq implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ String A02;

    public CallableC55028RXq(int i, int i2, String str) {
        this.A02 = str;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x008d, code lost:
    
        if (r4 != 270) goto L106;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        int i;
        int i2;
        int width;
        String str = this.A02;
        int i3 = this.A01;
        int i4 = this.A00;
        int i5 = 0;
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                i5 = 180;
            } else if (attributeInt == 6) {
                i5 = 90;
            } else if (attributeInt == 8) {
                i5 = 270;
            }
        } catch (IOException unused) {
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        int i6 = 1;
        options2.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options2);
        if (i5 % 180 != 0) {
            i = options2.outHeight;
            i2 = options2.outWidth;
        } else {
            i = options2.outWidth;
            i2 = options2.outHeight;
        }
        if (i2 > i4 || i > i3) {
            int i7 = i2 / 2;
            int i8 = i / 2;
            while (i7 / i6 >= i4 && i8 / i6 >= i3) {
                i6 *= 2;
            }
        }
        options.inSampleSize = i6;
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(str), null, options);
        if (bitmapDecodeStream == null) {
            return null;
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        if (i5 != 0) {
            matrixA0T.postRotate(i5, bitmapDecodeStream.getWidth() / 2.0f, bitmapDecodeStream.getHeight() / 2.0f);
        }
        if (i5 == 0) {
            width = bitmapDecodeStream.getWidth();
            matrixA0T.postScale(-1.0f, 1.0f, width, 0.0f);
        } else {
            if (i5 != 90) {
                if (i5 != 180) {
                }
                width = bitmapDecodeStream.getWidth();
                matrixA0T.postScale(-1.0f, 1.0f, width, 0.0f);
            }
            width = bitmapDecodeStream.getHeight();
            matrixA0T.postScale(-1.0f, 1.0f, width, 0.0f);
        }
        try {
            int width2 = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            AbstractC11090Sv.A00(bitmapDecodeStream);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width2, height, matrixA0T, true);
            C24750yX.A0C(bitmapCreateBitmap);
            if (!bitmapDecodeStream.equals(bitmapCreateBitmap)) {
                bitmapDecodeStream.recycle();
                return bitmapCreateBitmap;
            }
        } catch (OutOfMemoryError unused2) {
        }
        return bitmapDecodeStream;
    }
}
