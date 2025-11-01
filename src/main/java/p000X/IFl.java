package p000X;

import android.graphics.Path;

/* loaded from: classes8.dex */
public final class IFl extends C0JW implements InterfaceC44325Kuk {

    /* renamed from: $t */
    public final int f2250$t;
    public final long A00;

    public IFl(long j, int i) {
        this.f2250$t = i;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        int i = this.f2250$t;
        C24750yX.A0G(path, 0);
        long j = this.A00;
        long j2 = JJ2.A00;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        if (i != 0) {
            path.moveTo(fIntBitsToFloat, fIntBitsToFloat2);
        } else {
            path.lineTo(fIntBitsToFloat, fIntBitsToFloat2);
        }
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f2250$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof IFl)) {
            return false;
        }
        IFl iFl = (IFl) obj;
        if (iFl.f2250$t != i) {
            return false;
        }
        long j = this.A00;
        long j2 = iFl.A00;
        long j3 = JJ2.A00;
        return j == j2;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = JJ2.A00;
        return C18O.A00(j);
    }
}
