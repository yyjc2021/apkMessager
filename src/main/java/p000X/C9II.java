package p000X;

/* renamed from: X.9II, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9II extends C0JW implements InterfaceC118405he {
    public Long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9II) {
                C9II c9ii = (C9II) obj;
                if (!C24750yX.areEqual(this.A03, c9ii.A03) || !C24750yX.areEqual(this.A01, c9ii.A01) || !C24750yX.areEqual(this.A04, c9ii.A04) || !C24750yX.areEqual(this.A00, c9ii.A00) || !C24750yX.areEqual(this.A02, c9ii.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C18P.A05(this.A03) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
