package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0DY, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DY {
    public static void A00(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null) {
            C0CO.A02(inputStream);
        } else if (outputStream != null) {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i);
                }
            }
        } else {
            C0CO.A02(outputStream);
        }
        throw C0RU.createAndThrow();
    }
}
