package p000X;

/* renamed from: X.4t1 */
/* loaded from: classes4.dex */
public final class C103674t1 {
    public final int A00;
    public final String A01;

    public C103674t1(String str, int i) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C103674t1) {
                C103674t1 c103674t1 = (C103674t1) obj;
                if (!C24750yX.areEqual(this.A01, c103674t1.A01) || this.A00 != c103674t1.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0p("WorkGenerationalId(workSpecId=", this.A01, ", generation=", ')', this.A00);
    }
}
