package p000X;

/* renamed from: X.70v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509970v extends C0JW implements InterfaceC21900AcK {
    public final C131036Em A00;
    public final CharSequence A01;

    public C1509970v(C131036Em c131036Em, CharSequence charSequence) {
        this.A00 = c131036Em;
        this.A01 = charSequence;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509970v) {
                C1509970v c1509970v = (C1509970v) obj;
                if (!C24750yX.areEqual(this.A00, c1509970v.A00) || !C24750yX.areEqual(this.A01, c1509970v.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public C1509970v() {
        this(null, null);
    }
}
