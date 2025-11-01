package p000X;

import android.graphics.Path;

/* loaded from: classes8.dex */
public final class IFm extends C0JW implements InterfaceC44325Kuk {

    /* renamed from: $t */
    public final int f2251$t;
    public final long A00;
    public final long A01;

    public IFm(long j, long j2, int i) {
        this.f2251$t = i;
        if (i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
    }

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        if (this.f2251$t == 0) {
            C24750yX.A0G(path, 0);
            long j = this.A01;
            long j2 = JJ2.A00;
            path.addOval(C41735Jmg.A01(AbstractC36439HSu.A01(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A00), Path.Direction.CW);
            return;
        }
        C24750yX.A0G(path, 0);
        long j3 = this.A00;
        long j4 = JJ2.A00;
        float fA01 = AbstractC36439HSu.A01(j3);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j3));
        long j5 = this.A01;
        path.quadTo(fA01, fIntBitsToFloat, AbstractC36439HSu.A01(j5), Float.intBitsToFloat(AbstractC36437HSs.A07(j5)));
    }

    public boolean equals(Object obj) {
        long j;
        long j2;
        if (this.f2251$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IFm)) {
                return false;
            }
            IFm iFm = (IFm) obj;
            if (iFm.f2251$t != 1) {
                return false;
            }
            long j3 = this.A00;
            long j4 = iFm.A00;
            long j5 = JJ2.A00;
            if (j3 != j4) {
                return false;
            }
            j = this.A01;
            j2 = iFm.A01;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IFm)) {
                return false;
            }
            IFm iFm2 = (IFm) obj;
            if (iFm2.f2251$t != 0) {
                return false;
            }
            long j6 = this.A01;
            long j7 = iFm2.A01;
            long j8 = JJ2.A00;
            if (j6 != j7) {
                return false;
            }
            j = this.A00;
            j2 = iFm2.A00;
        }
        return j == j2;
    }

    public int hashCode() {
        char c;
        int iA00;
        long j;
        if (this.f2251$t != 0) {
            long j2 = this.A00;
            long j3 = JJ2.A00;
            c = ' ';
            iA00 = AnonymousClass002.A00(j2);
            j = this.A01;
        } else {
            long j4 = this.A01;
            long j5 = JJ2.A00;
            c = ' ';
            iA00 = AnonymousClass002.A00(j4);
            j = this.A00;
        }
        return iA00 + ((int) (j ^ (j >>> c)));
    }
}
