package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Pair;
import java.nio.ByteBuffer;

/* renamed from: X.2CG */
/* loaded from: classes2.dex */
public abstract class C2CG {
    public static boolean A00;
    public static boolean A01;
    public static final C0K4 A02 = AnonymousClass016.A01(C2CH.A00);

    public static final int A00(Bitmap.Config config) {
        if (config != null) {
            switch (AbstractC54682cA.A00[config.ordinal()]) {
                case 1:
                case 6:
                case 7:
                    return 4;
                case 2:
                    return 1;
                case 3:
                case 4:
                    return 2;
                case 5:
                    return 8;
            }
        }
        throw AnonymousClass001.A0q("The provided Bitmap.Config is not supported");
    }

    public static final int A01(Bitmap.Config config, int i, int i2) {
        if (i <= 0) {
            throw AbstractC10760Rg.A03("width must be > 0, width is: ", i);
        }
        if (i2 <= 0) {
            throw AbstractC10760Rg.A03("height must be > 0, height is: ", i2);
        }
        int iA00 = A00(config);
        int i3 = i * i2 * iA00;
        if (i3 > 0) {
            return i3;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("size must be > 0: size: ");
        sbA0k.append(i3);
        sbA0k.append(", width: ");
        sbA0k.append(i);
        sbA0k.append(", height: ");
        sbA0k.append(i2);
        sbA0k.append(", pixelSize: ");
        sbA0k.append(iA00);
        throw AnonymousClass001.A0P(sbA0k.toString());
    }

    public static final Pair A02(Uri uri) {
        int i;
        C24750yX.A0G(uri, 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        int i2 = options.outWidth;
        if (i2 == -1 || (i = options.outHeight) == -1) {
            return null;
        }
        return C18O.A09(Integer.valueOf(i2), i);
    }

    public static final ByteBuffer A03() {
        ByteBuffer byteBuffer = (ByteBuffer) (A01 ? C48902Dq.A02.get() : ((C0KE) A02.getValue()).A3k());
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C48902Dq.A00);
        C24750yX.A0C(byteBufferAllocate);
        return byteBufferAllocate;
    }

    public static final void A04(ByteBuffer byteBuffer) {
        if (A01) {
            return;
        }
        ((C0KE) A02.getValue()).Cmm(byteBuffer);
    }
}
