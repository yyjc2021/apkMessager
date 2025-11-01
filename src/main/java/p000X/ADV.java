package p000X;

/* loaded from: classes5.dex */
public final class ADV implements InterfaceC21880Abz {
    public String A00;
    public boolean A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADV) {
                ADV adv = (ADV) obj;
                if (this.A01 != adv.A01 || this.A02 != adv.A02 || !C24750yX.areEqual(this.A00, adv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A01), this.A02));
    }
}
