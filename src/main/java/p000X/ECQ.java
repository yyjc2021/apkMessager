package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
public abstract class ECQ {
    public int A00;
    public ByteBuffer A01;

    public static float A01(ECQ ecq, int i) {
        return ecq.A01.getFloat(i + ecq.A00);
    }

    public static int A02(ECQ ecq, int i) {
        return ecq.A01.getInt(i + ecq.A00);
    }

    public static String A03(ByteBuffer byteBuffer, int i) {
        int i2 = i + byteBuffer.getInt(i);
        if (byteBuffer.hasArray()) {
            return new String(byteBuffer.array(), byteBuffer.arrayOffset() + i2 + 4, byteBuffer.getInt(i2), C1EN.A0A);
        }
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferOrder.getInt(i2);
        byte[] bArr = new byte[i3];
        byteBufferOrder.position(i2 + 4);
        byteBufferOrder.get(bArr);
        return new String(bArr, 0, i3, C1EN.A0A);
    }

    public final int A04() {
        return A08(8);
    }

    public final int A05() {
        return A08(4);
    }

    public final int A06() {
        return A08(10);
    }

    public final int A07() {
        return A08(12);
    }

    public int A08(int i) {
        int i2 = this.A00;
        int i3 = i2 - this.A01.getInt(i2);
        if (i < this.A01.getShort(i3)) {
            return this.A01.getShort(i3 + i);
        }
        return 0;
    }

    public int A09(int i) {
        int i2 = i + this.A00;
        return i2 + this.A01.getInt(i2) + 4;
    }

    public int A0A(int i) {
        int i2 = i + this.A00;
        return this.A01.getInt(i2 + this.A01.getInt(i2));
    }

    public String A0B(int i) {
        int i2 = i + this.A01.getInt(i);
        if (this.A01.hasArray()) {
            return new String(this.A01.array(), this.A01.arrayOffset() + i2 + 4, this.A01.getInt(i2), C1EN.A0A);
        }
        ByteBuffer byteBufferOrder = this.A01.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferOrder.getInt(i2);
        byte[] bArr = new byte[i3];
        byteBufferOrder.position(i2 + 4);
        byteBufferOrder.get(bArr);
        return new String(bArr, 0, i3, C1EN.A0A);
    }
}
