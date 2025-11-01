package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* renamed from: X.0aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12580aL {
    public static final byte[] A00(byte[] bArr) throws IOException {
        C24750yX.A0G(bArr, 0);
        Deflater deflater = new Deflater(9);
        deflater.setInput(bArr);
        deflater.finish();
        int length = bArr.length + 32;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        byte[] bArr2 = new byte[length];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C18960nH.A0S("ZlibCompressionUtil", e, "got io exception closing ByteArrayOutputStream");
        }
        deflater.end();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }

    public static final byte[] A01(byte[] bArr, int i, int i2) throws IOException {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, i, i2);
        int i3 = i2 * 2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        byte[] bArr2 = new byte[i3];
        while (!inflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2, 0, i3));
        }
        byteArrayOutputStream.close();
        inflater.end();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }
}
