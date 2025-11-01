package p000X;

/* renamed from: X.93v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1921593v implements InterfaceC21880Abz {
    public final int A01;
    public final InterfaceC78183kB A02;
    public final CharSequence A03;
    public final boolean A04;
    public final boolean A06;
    public final boolean A07;
    public final boolean A05 = true;
    public final float A00 = 1.3f;

    public C1921593v(InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, int i, boolean z, boolean z2, boolean z3) {
        this.A01 = i;
        this.A04 = z;
        this.A06 = z2;
        this.A07 = z3;
        this.A03 = charSequence;
        this.A02 = interfaceC78183kB;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1921593v) {
                C1921593v c1921593v = (C1921593v) obj;
                if (this.A01 != c1921593v.A01 || this.A04 != c1921593v.A04 || this.A06 != c1921593v.A06 || this.A07 != c1921593v.A07 || !C24750yX.areEqual(this.A03, c1921593v.A03) || !C24750yX.areEqual(this.A02, c1921593v.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A02((C2N6.A02((C2N6.A02(this.A01 + 31, this.A04) * 31) + 1231, this.A06) * 31) + Float.floatToIntBits(1.3f), this.A07)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CountdownViewState{durationSeconds=");
        sbA0k.append(this.A01);
        sbA0k.append(", enteredFlexMode=");
        sbA0k.append(this.A04);
        sbA0k.append(", isThreadNameAndTileViewEnabled=");
        sbA0k.append(true);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A06);
        sbA0k.append(", maxDesiredFontScale=");
        sbA0k.append(1.3f);
        sbA0k.append(", shouldHideView=");
        sbA0k.append(this.A07);
        sbA0k.append(", threadName=");
        sbA0k.append((Object) this.A03);
        sbA0k.append(", threadTileViewData=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }
}
