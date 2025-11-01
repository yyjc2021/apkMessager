package p000X;

import android.content.Context;
import com.facebook.xzdecoder.XzInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* renamed from: X.0EQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EQ extends AbstractC16240gi {
    @Override // p000X.AbstractC16240gi
    public void A01() {
        File file = this.A00;
        if (file == null) {
            C0OO.A00(file);
            throw C0RU.createAndThrow();
        }
        C0CT.A01(2147483648L, "AppUnpacker.fsync", -283075799);
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
                C0CT.A00(2147483648L, -1677413782);
            } finally {
            }
        } catch (Throwable th) {
            C0CT.A00(2147483648L, -1948416264);
            throw th;
        }
    }

    @Override // p000X.AbstractC16240gi
    public boolean A02(Context context, byte[] bArr) {
        File file = this.A00;
        if (file != null) {
            return !file.exists();
        }
        C0OO.A00(file);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC16240gi
    public InputStream A00(Context context) {
        return new XzInputStream(super.A00(context));
    }
}
