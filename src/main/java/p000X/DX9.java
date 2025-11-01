package p000X;

/* loaded from: classes6.dex */
public final class DX9 implements InterfaceC21900AcK {
    public final String A00;
    public final boolean A01;

    public DX9(String str, boolean z) {
        C2N6.A07(str, "initialSearchQuery");
        this.A00 = str;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DX9) {
                DX9 dx9 = (DX9) obj;
                if (!C24750yX.areEqual(this.A00, dx9.A00) || this.A01 != dx9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }
}
