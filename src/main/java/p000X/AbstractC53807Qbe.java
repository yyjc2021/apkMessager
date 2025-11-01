package p000X;

/* renamed from: X.Qbe */
/* loaded from: classes10.dex */
public abstract class AbstractC53807Qbe {
    public static void A00(char[] byte1, byte byte2, byte byte3, byte byte4, byte resultArr, int resultPos) throws Pd4 {
        if (byte3 > -65 || AbstractC50864Ofz.A03(byte2, byte3) != 0 || byte4 > -65 || resultArr > -65) {
            throw Pd4.A01("Protocol message had invalid UTF-8.");
        }
        AbstractC50865Og0.A1G(AbstractC50865Og0.A04(byte2, byte3, byte4), resultArr & 63, byte1, resultPos);
    }

    public static void A01(char[] byte1, byte byte2, byte byte3, byte resultArr, int resultPos) throws Pd4 {
        if (byte3 > -65 || (byte2 != -32 ? !(byte2 != -19 || byte3 < -96) : byte3 < -96) || resultArr > -65) {
            throw Pd4.A01("Protocol message had invalid UTF-8.");
        }
        byte1[resultPos] = (char) (((byte2 & 15) << 12) | ((byte3 & 63) << 6) | (resultArr & 63));
    }

    public static void A02(char[] byte1, byte byte2, byte resultArr, int resultPos) throws Pd4 {
        if (byte2 < -62 || resultArr > -65) {
            throw Pd4.A01("Protocol message had invalid UTF-8.");
        }
        byte1[resultPos] = (char) (((byte2 & 31) << 6) | (resultArr & 63));
    }
}
