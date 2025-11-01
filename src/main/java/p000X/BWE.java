package p000X;

/* loaded from: classes6.dex */
public final class BWE extends C0JW implements AnonymousClass859 {
    public C6FS A00;
    public Long A01;
    public String A02;
    public String A03;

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
            if (obj instanceof BWE) {
                BWE bwe = (BWE) obj;
                if (this.A00 != bwe.A00 || !C24750yX.areEqual(this.A03, bwe.A03) || !C24750yX.areEqual(this.A01, bwe.A01) || !C24750yX.areEqual(this.A02, bwe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AnonymousClass859
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A03;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A03, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
