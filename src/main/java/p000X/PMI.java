package p000X;

/* loaded from: classes10.dex */
public class PMI extends PMM {
    public final byte[] zza;

    public PMI(byte[] bArr) {
        if (bArr == null) {
            throw null;
        }
        this.zza = bArr;
    }

    @Override // p000X.RKQ
    public final boolean equals(Object obj) {
        int iA01;
        if (obj != this) {
            if (!(obj instanceof RKQ) || (iA01 = A01()) != ((RKQ) obj).A01()) {
                return false;
            }
            if (iA01 != 0) {
                if (!(obj instanceof PMI)) {
                    return obj.equals(this);
                }
                PMI pmi = (PMI) obj;
                int i = super.zza;
                int i2 = ((RKQ) pmi).zza;
                if (i != 0 && i2 != 0 && i != i2) {
                    return false;
                }
                if (iA01 > pmi.A01()) {
                    throw AbstractC50865Og0.A0i(iA01);
                }
                byte[] bArr = this.zza;
                byte[] bArr2 = pmi.zza;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iA01) {
                    if (bArr[i3] != bArr2[i4]) {
                        return false;
                    }
                    i3++;
                    i4++;
                }
            }
        }
        return true;
    }
}
