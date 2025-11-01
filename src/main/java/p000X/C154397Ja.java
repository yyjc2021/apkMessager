package p000X;

/* renamed from: X.7Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154397Ja extends C0JW implements AnonymousClass859 {
    public C6FS A00;
    public Long A01;
    public Long A02;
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
            if (obj instanceof C154397Ja) {
                C154397Ja c154397Ja = (C154397Ja) obj;
                if (!C24750yX.areEqual(this.A02, c154397Ja.A02) || !C24750yX.areEqual(this.A01, c154397Ja.A01) || this.A00 != c154397Ja.A00 || !C24750yX.areEqual(this.A03, c154397Ja.A03)) {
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
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A03(this.A00, ((AnonymousClass001.A00(this.A02) * 31) + AbstractC93734aB.A02(this.A01)) * 31));
    }
}
