package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TFr {
    public EnumC56750SUk A00;
    public Boolean A01;
    public Number A02;
    public Number A03;

    public TFr(EnumC56750SUk enumC56750SUk, Boolean bool, Number number, Number number2) {
        this.A02 = number;
        this.A00 = enumC56750SUk;
        this.A03 = number2;
        this.A01 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TFr) {
                TFr tFr = (TFr) obj;
                if (!C24750yX.areEqual(this.A02, tFr.A02) || this.A00 != tFr.A00 || !C24750yX.areEqual(this.A03, tFr.A03) || !C24750yX.areEqual(this.A01, tFr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, (C2N6.A03(this.A02) * 31) + AbstractC165647oU.A08(this.A00)));
    }
}
