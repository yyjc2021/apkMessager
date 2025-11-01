package p000X;

/* renamed from: X.9IE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IE extends C0JW implements AnonymousClass859 {
    public final C6FS A00;
    public final CharSequence A01;

    public C9IE(C6FS c6fs, CharSequence charSequence) {
        this.A01 = charSequence;
        this.A00 = c6fs;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A00.requiredCapability;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IE) {
                C9IE c9ie = (C9IE) obj;
                if (!C24750yX.areEqual(this.A01, c9ie.A01) || this.A00 != c9ie.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AnonymousClass859
    public CharSequence getText() {
        return this.A01;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }
}
