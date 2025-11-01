package p000X;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class BSM extends C0JW {

    /* renamed from: $t */
    public final int f1072$t;
    public long A00;
    public Object A01;

    public BSM(C23924BRb c23924BRb, int i, long j) {
        this.f1072$t = i;
        C24750yX.A0G(c23924BRb, 1);
        this.A01 = c23924BRb;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f1072$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSM)) {
                    return false;
                }
                BSM bsm = (BSM) obj;
                return bsm.f1072$t == 0 && C24750yX.areEqual(this.A01, bsm.A01) && this.A00 == bsm.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof BSM) {
                    return false;
                }
                BSM bsm2 = (BSM) obj;
                return bsm2.f1072$t == i && C24750yX.areEqual(this.A01, bsm2.A01) && this.A00 == bsm2.A00;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof BSM) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (obj instanceof BSM) {
                    return false;
                }
                BSM bsm3 = (BSM) obj;
                return bsm3.f1072$t == i2 && this.A00 == bsm3.A00 && C24750yX.areEqual(this.A01, bsm3.A01);
            default:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (obj instanceof BSM) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iA00;
        switch (this.f1072$t) {
            case 3:
            case 4:
                iA03 = AbstractC22358AkJ.A03(this.A00);
                iA00 = AnonymousClass001.A00(this.A01);
                break;
            default:
                iA03 = C18N.A06(this.A01);
                iA00 = C18O.A00(this.A00);
                break;
        }
        return iA03 + iA00;
    }

    public BSM(long j, Object obj, int i) {
        this.f1072$t = i;
        this.A00 = j;
        this.A01 = obj;
    }

    public BSM() {
        this.f1072$t = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        long jA00 = JF1.A00(0.0f, 0.0f);
        this.f1072$t = 0;
        this.A01 = arrayListA0t;
        this.A00 = jA00;
    }
}
