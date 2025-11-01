package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class KHP implements InterfaceC55819RqF {
    public static final C4AP A03 = C42365K4t.A00;
    public int A00;
    public Integer A01 = C0RG.A01;
    public boolean A02;

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be6(Context context, Uri uri) {
        int i;
        int i2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.A02 && (i = this.A00) > 0) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(uri.getPath(), options);
            if (this.A01.intValue() != 1) {
                int iMax = Math.max(options.outWidth, options.outHeight);
                i2 = 1;
                while (iMax / i2 > i) {
                    String str = options.outMimeType;
                    i2 = (str == null || !str.equals("image/jpeg")) ? i2 + 1 : i2 * 2;
                }
            } else {
                int i3 = options.outHeight;
                int i4 = options.outWidth;
                i2 = 1;
                if (i3 > i || i4 > i) {
                    int i5 = i3 / 2;
                    int i6 = i4 / 2;
                    while (i5 / i2 >= i && i6 / i2 >= i) {
                        i2 *= 2;
                    }
                }
            }
            options.inSampleSize = i2;
            options.inJustDecodeBounds = false;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(uri.getPath(), options);
        if (bitmapDecodeFile == null) {
            throw AnonymousClass001.A0O();
        }
        C2D2 c2d2A00 = C2D2.A00(C2D2.A05, A03, bitmapDecodeFile);
        C24750yX.A0K(c2d2A00, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<android.graphics.Bitmap>");
        return c2d2A00;
    }

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be7(Context context, Uri uri, CallerContext callerContext) {
        C24750yX.A0G(uri, 1);
        return Be6(context, uri);
    }
}
