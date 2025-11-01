package p000X;

/* renamed from: X.KPc */
/* loaded from: classes8.dex */
public final class C42880KPc implements InterfaceC44198Ksg {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42880KPc) {
                C42880KPc c42880KPc = (C42880KPc) obj;
                if (!C24750yX.areEqual(this.A00, c42880KPc.A00) || !C24750yX.areEqual(this.A01, c42880KPc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("FBStoriesTextToolInput(composerType=", this.A00, ", text=", this.A01);
    }
}
