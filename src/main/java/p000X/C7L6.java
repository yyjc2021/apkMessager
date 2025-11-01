package p000X;

/* renamed from: X.7L6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7L6 extends AbstractC35882H5u {
    public C6FS A00;
    public String A01;
    public String A02;

    @Override // p000X.AbstractC35882H5u
    public String A00() {
        return this.A02;
    }

    @Override // p000X.AbstractC35882H5u, p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7L6) {
                C7L6 c7l6 = (C7L6) obj;
                if (this.A00 != c7l6.A00 || !C24750yX.areEqual(this.A01, c7l6.A01) || !C24750yX.areEqual(this.A02, c7l6.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AnonymousClass859
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A01;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, C18N.A06(this.A00)));
    }
}
