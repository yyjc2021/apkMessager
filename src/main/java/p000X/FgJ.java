package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class FgJ {
    public int A00;
    public C32748Fal A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FgJ) {
                FgJ fgJ = (FgJ) obj;
                if (!C24750yX.areEqual(this.A01, fgJ.A01) || !C24750yX.areEqual(this.A02, fgJ.A02) || this.A00 != fgJ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31) + this.A00;
    }
}
