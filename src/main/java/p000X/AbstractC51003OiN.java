package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.OiN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51003OiN implements C6KZ {
    public C132246Kc A00;
    public ByteBuffer A01;
    public C132246Kc A02;
    public C132246Kc A03;
    public ByteBuffer A04;
    public boolean A05;
    public C132246Kc A06;

    public AbstractC51003OiN() {
        ByteBuffer byteBuffer = C6KZ.A00;
        this.A04 = byteBuffer;
        this.A01 = byteBuffer;
        C132246Kc c132246Kc = C132246Kc.A04;
        this.A02 = c132246Kc;
        this.A03 = c132246Kc;
        this.A00 = c132246Kc;
        this.A06 = c132246Kc;
    }

    public final ByteBuffer A02(int i) {
        if (this.A04.capacity() < i) {
            this.A04 = AbstractC44813L6s.A0l(i);
        } else {
            this.A04.clear();
        }
        ByteBuffer byteBuffer = this.A04;
        this.A01 = byteBuffer;
        return byteBuffer;
    }

    public C132246Kc A03(C132246Kc c132246Kc) {
        return c132246Kc;
    }

    public void A04() {
    }

    public void A05() {
    }

    public void A06() {
    }

    @Override // p000X.C6KZ
    public final C132246Kc AHR(C132246Kc c132246Kc) {
        this.A02 = c132246Kc;
        C132246Kc c132246KcA03 = A03(c132246Kc);
        this.A03 = c132246KcA03;
        return !BV1() ? C132246Kc.A04 : c132246KcA03;
    }

    @Override // p000X.C6KZ
    public ByteBuffer B3i() {
        ByteBuffer byteBuffer = this.A01;
        this.A01 = C6KZ.A00;
        return byteBuffer;
    }

    @Override // p000X.C6KZ
    public boolean BV1() {
        return this.A03 != C132246Kc.A04;
    }

    @Override // p000X.C6KZ
    public boolean BX2() {
        return this.A05 && this.A01 == C6KZ.A00;
    }

    @Override // p000X.C6KZ
    public final void CkR() {
        this.A05 = true;
        A05();
    }

    @Override // p000X.C6KZ
    public final void flush() {
        this.A01 = C6KZ.A00;
        this.A05 = false;
        this.A00 = this.A02;
        this.A06 = this.A03;
        A04();
    }

    @Override // p000X.C6KZ
    public final void reset() {
        flush();
        this.A04 = C6KZ.A00;
        C132246Kc c132246Kc = C132246Kc.A04;
        this.A02 = c132246Kc;
        this.A03 = c132246Kc;
        this.A00 = c132246Kc;
        this.A06 = c132246Kc;
        A06();
    }
}
