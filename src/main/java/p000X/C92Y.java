package p000X;

/* renamed from: X.92Y */
/* loaded from: classes5.dex */
public final class C92Y extends C0JW implements InterfaceC21880Abz {
    public boolean A00 = true;
    public final int A01;
    public final C8KR A02;
    public final boolean A03;

    public C92Y(C8KR c8kr, int i, boolean z) {
        this.A02 = c8kr;
        this.A03 = z;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C92Y) {
                C92Y c92y = (C92Y) obj;
                if (!C24750yX.areEqual(this.A02, c92y.A02) || this.A03 != c92y.A03 || this.A01 != c92y.A01 || this.A00 != c92y.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01(C18N.A06(this.A02), this.A03) + this.A01) * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MsgrCallControlsViewState(callcontrolsViewState=");
        sbA0k.append(this.A02);
        sbA0k.append(", animateHideVertically=");
        sbA0k.append(this.A03);
        sbA0k.append(", callControlsHeight=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldShowTranslucentBackground=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
