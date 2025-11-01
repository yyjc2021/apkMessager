package p000X;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0Yg, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Yg {
    public static final byte[] A00 = {112, 114, 111, 0};
    public static final byte[] A01 = {112, 114, 109, 0};

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(String str, String str2, byte[] bArr) {
        byte[] bArr2 = C0Yh.A02;
        String str3 = ":";
        String str4 = ":";
        if (!Arrays.equals(bArr, bArr2) && !Arrays.equals(bArr, C0Yh.A03)) {
            str3 = "!";
        }
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(str4, "!");
            }
            if (str4.equals(str3)) {
                return str2.replace("!", str4);
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (!str2.contains("!") && !str2.contains(str4)) {
                if (!str2.endsWith(".apk")) {
                    if (!Arrays.equals(bArr, bArr2) && !Arrays.equals(bArr, C0Yh.A03)) {
                        str4 = "!";
                    }
                    return AbstractC10760Rg.A0k(str, str4, str2);
                }
            }
        }
        return str2;
    }

    public static void A02(C0YY c0yy, OutputStream outputStream) throws IOException {
        int i = 0;
        for (Map.Entry entry : c0yy.A08.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if ((((Number) entry.getValue()).intValue() & 1) != 0) {
                C0YZ.A00(outputStream, 2, iIntValue - i);
                C0YZ.A00(outputStream, 2, 0L);
                i = iIntValue;
            }
        }
    }

    public static void A03(C0YY c0yy, OutputStream outputStream, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        C0YZ.A00(outputStream, 2, str.getBytes(charset).length);
        C0YZ.A00(outputStream, 2, c0yy.A00);
        C0YZ.A00(outputStream, 4, c0yy.A03);
        C0YZ.A00(outputStream, 4, c0yy.A05);
        C0YZ.A00(outputStream, 4, c0yy.A04);
        outputStream.write(str.getBytes(charset));
    }

    public static void A01(C0YY c0yy, OutputStream outputStream) throws IOException {
        A02(c0yy, outputStream);
        int[] iArr = c0yy.A02;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            C0YZ.A00(outputStream, 2, i3 - i2);
            i++;
            i2 = i3;
        }
        int i4 = c0yy.A04;
        byte[] bArr = new byte[((((i4 * 2) + 8) - 1) & (-8)) / 8];
        Iterator itA10 = AnonymousClass001.A10(c0yy.A08);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            int iA01 = AnonymousClass001.A01(entryA13.getKey());
            int iA012 = AnonymousClass001.A01(entryA13.getValue());
            if ((iA012 & 2) != 0) {
                int i5 = iA01 / 8;
                bArr[i5] = (byte) ((1 << (iA01 % 8)) | bArr[i5]);
            }
            if ((iA012 & 4) != 0) {
                int i6 = iA01 + i4;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        outputStream.write(bArr);
    }
}
