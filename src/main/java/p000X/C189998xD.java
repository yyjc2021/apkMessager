package p000X;

/* renamed from: X.8xD */
/* loaded from: classes5.dex */
public final class C189998xD extends C0JW {
    public final int A00;
    public final long A01;
    public final C51033Oir A02;
    public final Integer A03;
    public final Integer A04;
    public final boolean A05;

    public C189998xD(C51033Oir c51033Oir, Integer num, Integer num2, int i, long j, boolean z) {
        this.A01 = j;
        this.A02 = c51033Oir;
        this.A03 = num;
        this.A05 = z;
        this.A04 = num2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189998xD) {
                C189998xD c189998xD = (C189998xD) obj;
                if (this.A01 != c189998xD.A01 || !C24750yX.areEqual(this.A02, c189998xD.A02) || this.A03 != c189998xD.A03 || this.A05 != c189998xD.A05 || this.A04 != c189998xD.A04 || this.A00 != c189998xD.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = AnonymousClass002.A03(this.A02, C18O.A00(this.A01) * 31);
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 1:
                str = "TOP";
                break;
            case 2:
                str = "LEFT";
                break;
            case 3:
                str = "BOTTOM";
                break;
            case 4:
                str = "RIGHT";
                break;
            case 5:
                str = "SCALE";
                break;
            case 6:
                str = "FADE";
                break;
            default:
                str = "NONE";
                break;
        }
        return ((AbstractC56782gY.A01(AbstractC93754aD.A05(str, iIntValue, iA03) * 31, this.A05) + AbstractC190038xI.A00(this.A04)) * 31) + this.A00;
    }
}
