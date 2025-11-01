package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.TNi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58549TNi {
    public static int A00(ByteBuffer byteBuffer, int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = (i + 7) >> 3;
        int i3 = i % 8;
        int i4 = i2 - 1;
        int iBitCount = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iBitCount += Integer.bitCount(255 & byteBuffer.get(i5));
        }
        byte b = byteBuffer.get(i4);
        if (i3 != 0) {
            b = (byte) (b | ((byte) (255 << i3)));
        }
        return (i2 * 8) - (iBitCount + Integer.bitCount(b & 255));
    }

    public static void A01(int i, ByteBuffer byteBuffer) {
        int i2 = i >> 3;
        byte b = byteBuffer.get(i2);
        byteBuffer.position(i2);
        byteBuffer.put((byte) (b - (((byte) (1 << (i & 7))) & b)));
    }

    public static void A02(int i, ByteBuffer byteBuffer) {
        int i2 = i >> 3;
        byte b = (byte) (((byte) (1 << (i & 7))) | byteBuffer.get(i2));
        byteBuffer.position(i2);
        byteBuffer.put(b);
    }
}
