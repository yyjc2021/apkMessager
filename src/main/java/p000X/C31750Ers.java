package p000X;

/* renamed from: X.Ers */
/* loaded from: classes7.dex */
public final class C31750Ers extends C0JW {
    public static final G6y A03 = new G6y();
    public C30596ETx A00;
    public EU0 A01;
    public EU3 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31750Ers) {
                C31750Ers c31750Ers = (C31750Ers) obj;
                if (!C24750yX.areEqual(this.A00, c31750Ers.A00) || !C24750yX.areEqual(this.A02, c31750Ers.A02) || !C24750yX.areEqual(this.A01, c31750Ers.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }
}
