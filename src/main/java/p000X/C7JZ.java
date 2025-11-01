package p000X;

/* renamed from: X.7JZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JZ extends C0JW implements AnonymousClass859 {
    public C6FS A00;
    public String A01;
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
            if (obj instanceof C7JZ) {
                C7JZ c7jz = (C7JZ) obj;
                if (!C24750yX.areEqual(this.A03, c7jz.A03) || !C24750yX.areEqual(this.A02, c7jz.A02) || !C24750yX.areEqual(this.A01, c7jz.A01) || this.A00 != c7jz.A00) {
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
        return C18N.A07(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))));
    }
}
