package p000X;

/* renamed from: X.Lpb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46074Lpb extends C0JW {
    public MZA A00;
    public C44961LEk A01;
    public C44961LEk A02;
    public C44961LEk A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46074Lpb) {
                C46074Lpb c46074Lpb = (C46074Lpb) obj;
                if (!C24750yX.areEqual(this.A00, c46074Lpb.A00) || !C24750yX.areEqual(this.A02, c46074Lpb.A02) || !C24750yX.areEqual(this.A01, c46074Lpb.A01) || !C24750yX.areEqual(this.A03, c46074Lpb.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00))));
    }
}
