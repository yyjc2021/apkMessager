package p000X;

/* renamed from: X.Lpk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46083Lpk extends C0JW {
    public boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46083Lpk) {
                C46083Lpk c46083Lpk = (C46083Lpk) obj;
                if (this.A01 != c46083Lpk.A01 || this.A00 != c46083Lpk.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A01), this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("RestrictData(isRestricted=", AbstractC22351AkC.A00(208), this.A01, this.A00);
    }
}
