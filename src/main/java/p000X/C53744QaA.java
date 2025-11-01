package p000X;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.QaA */
/* loaded from: classes10.dex */
public final class C53744QaA {
    public static final ByteBuffer A02;
    public ByteBuffer A00;
    public final Qly A01;

    static {
        ByteBuffer byteBufferA0l = AbstractC44813L6s.A0l(0);
        C24750yX.A0C(byteBufferA0l);
        A02 = byteBufferA0l;
    }

    public C53744QaA(C53230Q8d c53230Q8d, float f, float f2, int i, int i2, int i3) {
        Qly qly = new Qly();
        qly.A06 = i;
        qly.A03 = i3;
        qly.A02 = f;
        qly.A00 = f2;
        qly.A0I = c53230Q8d;
        qly.A01 = i / i2;
        qly.A0B = i / 400;
        int i4 = i / 65;
        qly.A08 = i4;
        int i5 = i4 * 2;
        qly.A09 = i5;
        qly.A0J = new short[i5];
        int i6 = i5 * i3;
        qly.A0K = new short[i6];
        qly.A0L = new short[i6];
        qly.A0M = new short[i6];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = qly;
        this.A00 = A02;
    }

    public final ByteBuffer A00() {
        Qly qly = this.A01;
        int i = qly.A04 * qly.A03 * 2;
        if (i <= 0) {
            return A02;
        }
        if (this.A00.capacity() < i) {
            this.A00 = AbstractC44813L6s.A0l(i);
        } else {
            this.A00.clear();
        }
        ShortBuffer shortBufferAsShortBuffer = this.A00.asShortBuffer();
        C24750yX.A0F(shortBufferAsShortBuffer);
        qly.A05(shortBufferAsShortBuffer);
        this.A00.limit(i);
        return this.A00;
    }

    public final void A01() {
        Qly qly = this.A01;
        int i = qly.A05;
        float f = qly.A02;
        float f2 = qly.A00;
        int i2 = qly.A04 + ((int) ((((i / (f / f2)) + qly.A0E) / (qly.A01 * f2)) + 0.5f));
        short[] sArr = qly.A0K;
        int i3 = qly.A09 * 2;
        short[] sArrA04 = Qly.A04(qly, sArr, i, i3 + i);
        qly.A0K = sArrA04;
        int i4 = qly.A03;
        int i5 = i3 * i4;
        for (int i6 = 0; i6 < i5; i6++) {
            sArrA04[(i4 * i) + i6] = 0;
        }
        qly.A05 += i3;
        Qly.A01(qly);
        if (qly.A04 > i2) {
            qly.A04 = i2;
        }
        qly.A05 = 0;
        qly.A0H = 0;
        qly.A0E = 0;
    }

    public final void A02(ByteBuffer byteBuffer) {
        Qly qly = this.A01;
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        C24750yX.A0C(shortBufferAsShortBuffer);
        int iRemaining = shortBufferAsShortBuffer.remaining();
        int i = qly.A03;
        int i2 = iRemaining / i;
        short[] sArrA04 = Qly.A04(qly, qly.A0K, qly.A05, i2);
        qly.A0K = sArrA04;
        shortBufferAsShortBuffer.get(sArrA04, qly.A05 * i, ((i * i2) * 2) / 2);
        qly.A05 += i2;
        Qly.A01(qly);
    }
}
