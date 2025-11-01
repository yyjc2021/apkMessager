package p000X;

/* renamed from: X.2J6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2J6 {
    public final int A00;
    public final String A01;

    public C2J6(String str, int i) {
        this.A01 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2J6) {
                C2J6 c2j6 = (C2J6) obj;
                if (!C24750yX.areEqual(this.A01, c2j6.A01) || this.A00 != c2j6.A00) {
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
        return AbstractC10760Rg.A0p("CacheKey(globalKey=", this.A01, ", index=", ')', this.A00);
    }
}
