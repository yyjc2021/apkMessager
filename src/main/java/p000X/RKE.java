package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* loaded from: classes10.dex */
public final class RKE implements Comparable {
    public int A00;
    public int A01;

    public final int A00(int i) {
        int i2 = this.A00;
        if (i == i2) {
            return this.A01;
        }
        int i3 = this.A01;
        int[] iArr = QCU.A00;
        return i > i2 ? iArr[i - i2] * i3 : i3 / iArr[i2 - i];
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKE rke = (RKE) obj;
        C24750yX.A0G(rke, 0);
        int iMax = Math.max(this.A00, rke.A00);
        return C24750yX.A00(A00(iMax), rke.A00(iMax));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RKE)) {
            return false;
        }
        RKE rke = (RKE) obj;
        C24750yX.A0G(rke, 0);
        int iMax = Math.max(this.A00, rke.A00);
        return C24750yX.A00(A00(iMax), rke.A00(iMax)) == 0;
    }

    public int hashCode() {
        throw AnonymousClass001.A0q("DecimalFraction is not supposed to be used as a hash key");
    }

    public String toString() {
        int i = QCU.A00[this.A00];
        int i2 = this.A01;
        String strA0Q = AbstractC10760Rg.A0Q(AbstractC18130li.A0D(ConstantsKt.CAMERA_ID_BACK, String.valueOf(i + (i2 % i))), '.', i2 / i);
        C24750yX.A0C(strA0Q);
        return strA0Q;
    }
}
