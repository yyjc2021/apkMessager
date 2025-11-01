package p000X;

/* renamed from: X.TsT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59564TsT implements Comparable {
    public final int A00;
    public final int A01;
    public final String A02;

    public C59564TsT(int i, int i2, String str) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = str;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C59564TsT c59564TsT = (C59564TsT) obj;
        C24750yX.A0G(c59564TsT, 0);
        int i = this.A01 - c59564TsT.A01;
        if (i != 0) {
            return i;
        }
        int i2 = this.A00 - c59564TsT.A00;
        return i2 == 0 ? this.A02.compareTo(c59564TsT.A02) : i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C59564TsT)) {
            return false;
        }
        C59564TsT c59564TsT = (C59564TsT) obj;
        return this.A01 == c59564TsT.A01 && this.A00 == c59564TsT.A00 && C24750yX.areEqual(this.A02, c59564TsT.A02);
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, (((629 + this.A01) * 37) + this.A00) * 37);
    }
}
