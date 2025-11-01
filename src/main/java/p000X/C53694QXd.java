package p000X;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.QXd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53694QXd {
    public static final void A00(Bitmap bitmap, File file, Integer num, int i) throws Throwable {
        String path = file.getPath();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                int iIntValue = num.intValue();
                Bitmap.CompressFormat compressFormat = iIntValue != 0 ? iIntValue != 3 ? iIntValue != 4 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
                try {
                    if (!bitmap.compress(compressFormat, i, fileOutputStreamA0b)) {
                        throw C18O.A0P(AbstractC36434HSp.A00(288), path);
                    }
                    fileOutputStreamA0b.close();
                } catch (IOException e) {
                    e = e;
                    throw new C51646Owt(AbstractC10760Rg.A0Z("I/O error while loading: ", path), e);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStreamA0b;
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    AbstractC44812L6r.A1T(file);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
            }
            AbstractC44812L6r.A1T(file);
            throw th;
        }
    }

    public final void A01(Bitmap bitmap, File file, Integer num, int i) throws Throwable {
        C24750yX.A0I(bitmap, num);
        Integer num2 = C0RG.A00;
        if (num == num2 || num == C0RG.A0N || num == C0RG.A0Y) {
            A00(bitmap, file, num, i);
            return;
        }
        Iterator it = C273518x.A02(16968).iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("canCompress");
        }
        A00(bitmap, file, num2, i);
    }
}
