package p000X;

/* loaded from: classes6.dex */
public final class CZJ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZJ) {
                CZJ czj = (CZJ) obj;
                if (this.A05 != czj.A05 || this.A04 != czj.A04 || this.A02 != czj.A02 || this.A03 != czj.A03 || this.A01 != czj.A01 || this.A00 != czj.A00 || this.A07 != czj.A07 || this.A06 != czj.A06 || this.A08 != czj.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((((((((((((((this.A05 * 31) + this.A04) * 31) + this.A02) * 31) + this.A03) * 31) + this.A01) * 31) + this.A00) * 31) + this.A07) * 31) + this.A06) * 31, this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OnComputePositionInfo(screenWidth=");
        sbA0k.append(this.A05);
        sbA0k.append(", screenHeight=");
        sbA0k.append(this.A04);
        sbA0k.append(", anchorX=");
        sbA0k.append(this.A02);
        sbA0k.append(", anchorY=");
        sbA0k.append(this.A03);
        sbA0k.append(", anchorWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", anchorHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", tooltipIntrinsicWidth=");
        sbA0k.append(this.A07);
        sbA0k.append(", tooltipIntrinsicHeight=");
        sbA0k.append(this.A06);
        sbA0k.append(", isRtl=");
        sbA0k.append(this.A08);
        return C18P.A0o(sbA0k);
    }
}
