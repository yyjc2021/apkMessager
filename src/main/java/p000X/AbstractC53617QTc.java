package p000X;

/* renamed from: X.QTc */
/* loaded from: classes10.dex */
public abstract class AbstractC53617QTc {
    public static String A00(final byte[] bytes) {
        StringBuilder sbA0l = AnonymousClass001.A0l(bytes.length * 2);
        for (byte b : bytes) {
            int i = b & 255;
            String strA00 = AnonymousClass000.A00(273);
            sbA0l.append(strA00.charAt(i / 16));
            sbA0l.append(strA00.charAt(i % 16));
        }
        return sbA0l.toString();
    }

    public static byte[] A01(String hex) {
        int length = hex.length();
        if (length % 2 != 0) {
            throw AnonymousClass001.A0L("Expected a string of even length");
        }
        int i = length / 2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            int iDigit = Character.digit(hex.charAt(i3), 16);
            int iDigit2 = Character.digit(hex.charAt(i3 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw AnonymousClass001.A0L("input is not hexadecimal");
            }
            bArr[i2] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }
}
