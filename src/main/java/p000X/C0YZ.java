package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0YZ, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0YZ {
    public static void A00(OutputStream outputStream, int i, long j) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        outputStream.write(bArr);
    }
}
