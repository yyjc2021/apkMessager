package p000X;

/* renamed from: X.ADa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21219ADa implements InterfaceC21880Abz {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21219ADa) {
                C21219ADa c21219ADa = (C21219ADa) obj;
                if (this.A01 != c21219ADa.A01 || !C24750yX.areEqual(this.A00, c21219ADa.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FullscreenInstructionViewState{isVisible=");
        sbA0k.append(this.A01);
        sbA0k.append(", text=");
        return AbstractC165647oU.A0b(this.A00, sbA0k);
    }
}
