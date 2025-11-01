package p000X;

/* renamed from: X.Lpc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46075Lpc extends C0JW {
    public C44961LEk A00;
    public C44961LEk A01;
    public C44961LEk A02;
    public C44961LEk A03;
    public C44961LEk A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46075Lpc) {
                C46075Lpc c46075Lpc = (C46075Lpc) obj;
                if (!C24750yX.areEqual(this.A01, c46075Lpc.A01) || !C24750yX.areEqual(this.A00, c46075Lpc.A00) || !C24750yX.areEqual(this.A02, c46075Lpc.A02) || !C24750yX.areEqual(this.A04, c46075Lpc.A04) || !C24750yX.areEqual(this.A03, c46075Lpc.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, C18N.A06(this.A01)))));
    }
}
