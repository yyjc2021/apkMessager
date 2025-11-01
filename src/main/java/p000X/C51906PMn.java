package p000X;

import java.nio.charset.Charset;

/* renamed from: X.PMn */
/* loaded from: classes10.dex */
public class C51906PMn extends AbstractC51907PMo {
    public final byte[] zza;

    public C51906PMn(byte[] bArr) {
        if (bArr == null) {
            throw null;
        }
        this.zza = bArr;
    }

    @Override // p000X.RKT
    public byte A02(int i) {
        return this.zza[i];
    }

    @Override // p000X.RKT
    public byte A03(int i) {
        return this.zza[i];
    }

    @Override // p000X.RKT
    public int A05() {
        return this.zza.length;
    }

    @Override // p000X.RKT
    public final int A06(int i, int i2) {
        return Qlj.A01(this.zza, i, i2);
    }

    @Override // p000X.RKT
    public final RKT A07() {
        int iA00 = RKT.A00(0, 47, A05());
        return iA00 == 0 ? RKT.A00 : new C51905PMm(this.zza, iA00);
    }

    @Override // p000X.RKT
    public final String A09(Charset charset) {
        return AbstractC50863Ofy.A0v(charset, this.zza, 0, A05());
    }

    @Override // p000X.RKT
    public final void A0A(QTW qtw) {
        ((C51904PMl) qtw).A0R(this.zza, A05());
    }

    @Override // p000X.RKT
    public final boolean A0B() {
        return AbstractC54026QmW.A04(this.zza, 0, A05());
    }

    @Override // p000X.RKT
    public final boolean equals(Object obj) {
        int iA05;
        if (obj != this) {
            if (!(obj instanceof RKT) || (iA05 = A05()) != ((RKT) obj).A05()) {
                return false;
            }
            if (iA05 != 0) {
                if (!(obj instanceof C51906PMn)) {
                    return obj.equals(this);
                }
                C51906PMn c51906PMn = (C51906PMn) obj;
                int iA04 = A04();
                int iA042 = c51906PMn.A04();
                if (iA04 != 0 && iA042 != 0 && iA04 != iA042) {
                    return false;
                }
                if (iA05 > c51906PMn.A05()) {
                    throw AbstractC50865Og0.A0i(iA05);
                }
                byte[] bArr = this.zza;
                byte[] bArr2 = c51906PMn.zza;
                int i = 0;
                int i2 = 0;
                while (i < iA05) {
                    if (bArr[i] != bArr2[i2]) {
                        return false;
                    }
                    i++;
                    i2++;
                }
            }
        }
        return true;
    }
}
