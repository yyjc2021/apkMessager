package p000X;

import android.net.Uri;

/* renamed from: X.Ot9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51426Ot9 extends AbstractC50940OhM {
    public int A00;
    public int A01;
    public Uri A02;
    public boolean A03;
    public byte[] A04;
    public final InterfaceC55508RjZ A05;

    public C51426Ot9(byte[] bArr) {
        C54231Qyj c54231Qyj = new C54231Qyj(bArr);
        super(false);
        this.A05 = c54231Qyj;
        AbstractC116205dI.A05(C18O.A1T(bArr.length));
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws OlK {
        A04(c6ob);
        this.A02 = c6ob.A06;
        byte[] bArr = ((C54231Qyj) this.A05).A00;
        this.A04 = bArr;
        long j = c6ob.A04;
        int length = bArr.length;
        if (j > length) {
            throw new OlK();
        }
        int i = (int) j;
        this.A01 = i;
        int i2 = length - i;
        this.A00 = i2;
        long j2 = c6ob.A03;
        if (j2 != -1) {
            this.A00 = AbstractC50863Ofy.A09(i2, j2);
        }
        this.A03 = true;
        A05(c6ob);
        return j2 == -1 ? this.A00 : j2;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        if (this.A03) {
            this.A03 = false;
            A02();
        }
        this.A02 = null;
        this.A04 = null;
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.A00;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.A04;
        AbstractC116205dI.A02(bArr2);
        System.arraycopy(bArr2, this.A01, bArr, i, iMin);
        this.A01 += iMin;
        this.A00 -= iMin;
        A03(iMin);
        return iMin;
    }
}
