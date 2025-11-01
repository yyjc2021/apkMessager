package p000X;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.CRC32;

/* renamed from: X.0SX, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0SX {
    public static void A00(OutputStream outputStream, byte[] bArr) throws IOException {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        long value = crc32.getValue();
        int i = 0;
        do {
            outputStream.write((byte) (value >>> (i * 8)));
            i++;
        } while (i < 4);
    }
}
