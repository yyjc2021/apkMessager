package p000X;

/* renamed from: X.J9j */
/* loaded from: classes8.dex */
public final class C40314J9j {
    public String A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40314J9j) {
                C40314J9j c40314J9j = (C40314J9j) obj;
                if (this.A02 != c40314J9j.A02 || !C24750yX.areEqual(this.A00, c40314J9j.A00) || !C24750yX.areEqual(this.A01, c40314J9j.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A00, AbstractC93734aB.A06(this.A02)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HeaderState(enabled=");
        sbA0k.append(this.A02);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A00);
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
