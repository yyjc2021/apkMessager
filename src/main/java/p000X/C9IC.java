package p000X;

/* renamed from: X.9IC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IC extends C0JW implements InterfaceC1519178w, AnonymousClass859, InterfaceC22344Ak5 {

    /* renamed from: $t */
    public final int f679$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C9IC(C6FS c6fs, Long l, String str, int i) {
        this.f679$t = i;
        this.A01 = l;
        this.A00 = c6fs;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return (C6FS) this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return ((C6FS) this.A00).requiredCapability;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f679$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof C9IC)) {
            return false;
        }
        C9IC c9ic = (C9IC) obj;
        return c9ic.f679$t == i && C24750yX.areEqual(this.A01, c9ic.A01) && this.A00 == c9ic.A00 && C24750yX.areEqual(this.A02, c9ic.A02);
    }

    @Override // p000X.AnonymousClass859
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A02;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass001.A00(this.A01) * 31));
    }
}
