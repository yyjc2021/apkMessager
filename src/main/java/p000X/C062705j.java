package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.05j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062705j {
    public static final C062805k A07 = new C062805k();
    public int A00;
    public int A01;
    public final int A02;
    public final C05P A03;
    public final ByteBuffer A04;
    public final ByteBuffer A05;
    public final ByteBuffer A06;

    public static final void A00(C062705j c062705j, C0KS c0ks, byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        while (i3 <= c062705j.A00) {
            ByteBuffer byteBuffer = c062705j.A04;
            if (byteBuffer.get(i3) == 1 && byteBuffer.getInt(i3 + 1) == i) {
                if (i3 < 0 || (i2 = c0ks.A00) == -1) {
                    return;
                }
                int i4 = i3 + i2;
                byteBuffer.position(i4 + 1);
                byteBuffer.put(bArr);
                byteBuffer.put(i4, (byte) 1);
                return;
            }
            i3 += c062705j.A02;
        }
    }

    public final void A01(int i) {
        int i2 = 0;
        while (i2 <= this.A00) {
            ByteBuffer byteBuffer = this.A04;
            if (byteBuffer.get(i2) == 1 && byteBuffer.getInt(i2 + 1) == i) {
                int i3 = i2;
                if (i2 >= 0) {
                    byteBuffer.position(i2);
                    int i4 = this.A02;
                    byteBuffer.put(new byte[i4]);
                    if (this.A00 <= i2) {
                        while (true) {
                            i2 -= i4;
                            if (i2 < 0) {
                                i2 = -1;
                                break;
                            } else if (byteBuffer.get(i2) == 1) {
                                break;
                            }
                        }
                        this.A00 = i2;
                    }
                    if (this.A01 > i3) {
                        this.A01 = i3;
                        return;
                    }
                    return;
                }
                return;
            }
            i2 += this.A02;
        }
    }

    public C062705j(C05P c05p, ByteBuffer byteBuffer, int i) {
        this.A04 = byteBuffer;
        this.A03 = c05p;
        int i2 = c05p.A00;
        this.A02 = i2;
        this.A05 = ByteBuffer.allocate(4);
        this.A06 = ByteBuffer.allocate(8);
        this.A00 = -1;
        int i3 = i2 * c05p.A02;
        if (i < i3 || byteBuffer.limit() < i) {
            throw AbstractC10760Rg.A03("Buffer is not suitable to store the current schema information. Should be at least ", i3);
        }
    }
}
