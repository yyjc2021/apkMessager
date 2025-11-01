package p000X;

/* renamed from: X.ADf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21224ADf implements InterfaceC21880Abz {
    public float A00;
    public int A01;
    public InterfaceC78183kB A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21224ADf) {
                C21224ADf c21224ADf = (C21224ADf) obj;
                if (this.A04 != c21224ADf.A04 || !C24750yX.areEqual(this.A03, c21224ADf.A03) || this.A01 != c21224ADf.A01 || this.A00 != c21224ADf.A00 || this.A05 != c21224ADf.A05 || this.A06 != c21224ADf.A06 || this.A07 != c21224ADf.A07 || this.A08 != c21224ADf.A08 || !C24750yX.areEqual(this.A02, c21224ADf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A04(this.A03, C2N6.A05(this.A04)) * 31) + this.A01) * 31) + Float.floatToIntBits(this.A00), this.A05), this.A06), this.A07), this.A08));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScreenSharingParticipantViewState{backgroundTintEnabled=");
        sbA0k.append(this.A04);
        sbA0k.append(", descriptionLabel=");
        sbA0k.append(this.A03);
        sbA0k.append(", descriptionSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", maxDesiredFontScale=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldRoundCorners=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldSetPipConstraints=");
        sbA0k.append(this.A06);
        sbA0k.append(", showProfileOverlay=");
        sbA0k.append(this.A07);
        sbA0k.append(", showStopButton=");
        sbA0k.append(this.A08);
        sbA0k.append(", tileViewData=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }
}
