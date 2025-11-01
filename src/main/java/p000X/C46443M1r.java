package p000X;

/* renamed from: X.M1r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46443M1r extends MZ9 {
    public String A00;
    public String A01;
    public String A02;

    @Override // p000X.MZ9
    public InterfaceC90034Hy A00() {
        return new L7M(AbstractC10760Rg.A0o(this.A01, this.A02, this.A00, '_', '_'));
    }

    @Override // p000X.MZ9
    public boolean equals(Object obj) {
        if (!(obj instanceof C46443M1r)) {
            return false;
        }
        C46443M1r c46443M1r = (C46443M1r) obj;
        return C24750yX.areEqual(this.A01, c46443M1r.A01) && C24750yX.areEqual(this.A02, c46443M1r.A02) && C24750yX.areEqual(this.A00, c46443M1r.A00);
    }

    @Override // p000X.MZ9
    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A01, this.A02, this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0o(this.A01, this.A02, this.A00, '_', '_');
    }
}
