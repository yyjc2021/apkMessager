package p000X;

/* renamed from: X.EtG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31780EtG extends C0JW implements InterfaceC22342Ak3 {
    public C6FS A00;
    public String A01;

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
            if (obj instanceof C31780EtG) {
                C31780EtG c31780EtG = (C31780EtG) obj;
                if (!C24750yX.areEqual(this.A01, c31780EtG.A01) || this.A00 != c31780EtG.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }
}
