package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.QiB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53895QiB {
    public int A00;
    public int A01;
    public int A02;
    public C53623QTt A03;
    public ByteBuffer A04;

    public AbstractC53895QiB() {
        C53623QTt c53623QTt = C53623QTt.A00;
        if (c53623QTt == null) {
            c53623QTt = new C53623QTt();
            C53623QTt.A00 = c53623QTt;
        }
        this.A03 = c53623QTt;
    }

    public static int A00(AbstractC53895QiB abstractC53895QiB, int i) {
        int i2 = i + abstractC53895QiB.A00;
        return abstractC53895QiB.A04.getInt(i2 + abstractC53895QiB.A04.getInt(i2));
    }

    public static int A01(AbstractC53895QiB abstractC53895QiB, int i) {
        int iA02 = abstractC53895QiB.A02(16);
        if (iA02 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = abstractC53895QiB.A04;
        int i2 = iA02 + abstractC53895QiB.A00;
        return byteBuffer.getInt(i2 + byteBuffer.getInt(i2) + 4 + (i * 4));
    }

    public int A02(int i) {
        if (i < this.A01) {
            return this.A04.getShort(this.A02 + i);
        }
        return 0;
    }
}
