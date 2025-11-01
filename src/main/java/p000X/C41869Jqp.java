package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.Jqp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41869Jqp {
    public static final Uri A00(Bitmap.CompressFormat compressFormat, Bitmap bitmap, N22 n22) {
        C24750yX.A0I(n22, bitmap);
        File fileA01 = n22.A01("tmp", ".jpg");
        A01(compressFormat, bitmap, fileA01, 100);
        return Uri.fromFile(fileA01);
    }

    public static final void A01(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file, int i) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (!bitmap.compress(compressFormat, i, fileOutputStream)) {
                    throw AnonymousClass001.A0H(AbstractC10760Rg.A0Z("cannot compress bitmap to file: ", file.getPath()));
                }
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0Z(AbstractC50862Ofx.A00(57), file.getPath()));
        }
    }

    public final void A02(Bitmap.CompressFormat compressFormat, C2D2 c2d2, File file) throws IOException {
        Bitmap bitmapA0D;
        if (c2d2 == null || !c2d2.A0A() || (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) == null) {
            throw AnonymousClass001.A0H("Input bitmap is null!");
        }
        A01(compressFormat, bitmapA0D, file, 100);
    }
}
