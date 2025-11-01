package p000X;

/* renamed from: X.PMm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51905PMm extends C51906PMn {
    public final int zzc;

    public C51905PMm(byte[] bArr, int i) {
        super(bArr);
        RKT.A00(0, i, bArr.length);
        this.zzc = i;
    }

    @Override // p000X.C51906PMn, p000X.RKT
    public final byte A02(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zza[i];
        }
        if (i < 0) {
            throw AbstractC50866Og1.A0e(i);
        }
        throw AbstractC50866Og1.A0f(i, i2);
    }

    @Override // p000X.C51906PMn, p000X.RKT
    public final int A05() {
        return this.zzc;
    }
}
