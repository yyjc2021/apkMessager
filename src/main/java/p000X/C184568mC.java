package p000X;

/* renamed from: X.8mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184568mC extends C0JW implements InterfaceC55946Rsz {
    public String A00;
    public String A01;
    public final long A02;
    public final String A03;

    public C184568mC(String str, long j) {
        this.A03 = str;
        this.A02 = j;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String AuP() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String BOL() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D0G(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D6k(String str) {
        this.A01 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public EnumC39845Ivq DEY() {
        return EnumC39845Ivq.A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C184568mC) {
                C184568mC c184568mC = (C184568mC) obj;
                if (!C24750yX.areEqual(this.A03, c184568mC.A03) || this.A02 != c184568mC.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A03) + C18O.A00(this.A02);
    }
}
