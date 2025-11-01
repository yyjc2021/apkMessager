package p000X;

/* loaded from: classes6.dex */
public final class C25 extends CPR {
    public long A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C25) {
                C25 c25 = (C25) obj;
                if (this.A00 != c25.A00 || this.A01 != c25.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC22358AkJ.A03(this.A00), this.A01);
    }
}
