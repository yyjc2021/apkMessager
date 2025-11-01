package p000X;

/* loaded from: classes6.dex */
public final class B6M extends CPA {
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof B6M) {
                B6M b6m = (B6M) obj;
                if (!C24750yX.areEqual(this.A01, b6m.A01) || !C24750yX.areEqual(this.A00, b6m.A00) || !C24750yX.areEqual(this.A03, b6m.A03) || !C24750yX.areEqual(this.A02, b6m.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, C18N.A06(this.A01))) + AnonymousClass001.A00(this.A02);
    }
}
