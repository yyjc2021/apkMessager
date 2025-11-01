package p000X;

/* renamed from: X.7JY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JY extends C0JW implements AnonymousClass859 {
    public long A00;
    public C6FS A01;
    public String A02;
    public String A03;

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A01;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A01.requiredCapability;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JY) {
                C7JY c7jy = (C7JY) obj;
                if (this.A00 != c7jy.A00 || !C24750yX.areEqual(this.A03, c7jy.A03) || !C24750yX.areEqual(this.A02, c7jy.A02) || this.A01 != c7jy.A01) {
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
        return C18N.A07(this.A01, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, C18O.A00(this.A00) * 31)));
    }
}
