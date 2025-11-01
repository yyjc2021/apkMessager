package p000X;

/* renamed from: X.4f8 */
/* loaded from: classes4.dex */
public final class C96274f8 {
    public double A00;
    public double A01;
    public double A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C96274f8) {
                C96274f8 c96274f8 = (C96274f8) obj;
                if (this.A05 != c96274f8.A05 || this.A07 != c96274f8.A07 || this.A06 != c96274f8.A06 || this.A04 != c96274f8.A04 || Double.compare(this.A00, c96274f8.A00) != 0 || Double.compare(this.A01, c96274f8.A01) != 0 || Double.compare(this.A02, c96274f8.A02) != 0 || this.A03 != c96274f8.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A05), this.A07), this.A06), this.A04) + AbstractC123145qx.A00(this.A00)) * 31) + AbstractC123145qx.A00(this.A01)) * 31) + AbstractC123145qx.A00(this.A02)) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FOASignalConfig(spfEnabled=");
        sbA0k.append(this.A05);
        sbA0k.append(", watchTimeSignalEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", spfSignalsParamEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", reelsEngagementSignalsEnabled=");
        sbA0k.append(this.A04);
        sbA0k.append(", fastScrollSpeedThreshold=");
        sbA0k.append(this.A00);
        sbA0k.append(", scrollStopScrollDurationMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", scrollStopTimeSinceLastScrollMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", enableVpvProcessor=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
