package p000X;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* renamed from: X.05f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062405f implements AnonymousClass101 {
    public int A00;
    public int A01;
    public int A02;
    public final byte[] A03 = new byte[50];
    public final byte[] A04 = new byte[50];

    public static int A00(C062405f c062405f, String str) {
        ByteBuffer byteBufferEncode = StandardCharsets.UTF_8.encode(str);
        if (byteBufferEncode == null) {
            c062405f.A01 = 0;
            return 0;
        }
        int i = byteBufferEncode.limit() > 50 ? 2 : 0;
        int iMin = Math.min(byteBufferEncode.limit(), 50);
        c062405f.A01 = iMin;
        byteBufferEncode.get(c062405f.A03, 0, iMin);
        return i;
    }

    public Object A01() {
        int i = this.A02;
        if (i >= 0) {
            return new String(this.A04, 0, i, StandardCharsets.UTF_8);
        }
        int i2 = -i;
        if (i2 == 1) {
            return Integer.valueOf(this.A00);
        }
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0V("Unsupported annotation value: ", i2));
    }

    @Override // p000X.AnonymousClass101
    public void DM7(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) this.A01);
        byteBuffer.put((byte) this.A02);
        byteBuffer.put(this.A03, 0, this.A01);
        int i = this.A02;
        if (i >= 0) {
            byteBuffer.put(this.A04, 0, i);
            return;
        }
        int i2 = -i;
        if (i2 != 1) {
            throw AbstractC10760Rg.A03("Unsupported annotation type: ", i2);
        }
        byteBuffer.putInt(this.A00);
    }

    @Override // p000X.AnonymousClass101
    public void Cko(ByteBuffer byteBuffer) {
        this.A01 = byteBuffer.get();
        this.A02 = byteBuffer.get();
        byteBuffer.get(this.A03, 0, this.A01);
        int i = this.A02;
        if (i >= 0) {
            byteBuffer.get(this.A04, 0, i);
            return;
        }
        int i2 = -i;
        if (i2 != 1) {
            throw AbstractC10760Rg.A03("Unsupported annotation type: ", i2);
        }
        this.A00 = byteBuffer.getInt();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(new String(this.A03, 0, this.A01, StandardCharsets.UTF_8));
        sbA0k.append("->");
        return AnonymousClass001.A0b(A01(), sbA0k);
    }
}
