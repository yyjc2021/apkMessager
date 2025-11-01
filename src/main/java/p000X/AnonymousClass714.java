package p000X;

/* renamed from: X.714, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass714 extends C0JW implements InterfaceC21900AcK {
    public final CKZ A00;
    public final boolean A01;

    public AnonymousClass714(CKZ ckz, boolean z) {
        this.A01 = z;
        this.A00 = ckz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass714) {
                AnonymousClass714 anonymousClass714 = (AnonymousClass714) obj;
                if (this.A01 != anonymousClass714.A01 || this.A00 != anonymousClass714.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public AnonymousClass714() {
        this(null, false);
    }
}
