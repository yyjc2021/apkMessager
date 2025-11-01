package p000X;

/* loaded from: classes10.dex */
public class PMQ extends PMR {
    public byte[] zza;

    public int A06() {
        if (this instanceof PMP) {
            return ((PMP) this).zzc;
        }
        return 0;
    }

    @Override // p000X.RKU
    public final boolean equals(Object obj) {
        int iA03;
        if (obj != this) {
            if (!(obj instanceof RKU) || (iA03 = A03()) != ((RKU) obj).A03()) {
                return false;
            }
            if (iA03 != 0) {
                if (!(obj instanceof PMQ)) {
                    return obj.equals(this);
                }
                PMQ pmq = (PMQ) obj;
                int i = this.zzc;
                int i2 = pmq.zzc;
                if (i != 0 && i2 != 0 && i != i2) {
                    return false;
                }
                if (iA03 > pmq.A03()) {
                    throw AbstractC50865Og0.A0i(iA03);
                }
                byte[] bArr = this.zza;
                byte[] bArr2 = pmq.zza;
                int iA06 = A06();
                int i3 = iA06 + iA03;
                int iA062 = pmq.A06();
                while (iA06 < i3) {
                    if (bArr[iA06] != bArr2[iA062]) {
                        return false;
                    }
                    iA06++;
                    iA062++;
                }
            }
        }
        return true;
    }
}
