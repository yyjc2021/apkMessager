package p000X;

/* renamed from: X.JnE */
/* loaded from: classes8.dex */
public final class C41769JnE {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C41769JnE() {
        this(null, null, null, null, false, true, false, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41769JnE) {
                C41769JnE c41769JnE = (C41769JnE) obj;
                if (!C24750yX.areEqual(this.A01, c41769JnE.A01) || !C24750yX.areEqual(this.A02, c41769JnE.A02) || !C24750yX.areEqual(this.A03, c41769JnE.A03) || !C24750yX.areEqual(this.A00, c41769JnE.A00) || this.A04 != c41769JnE.A04 || this.A05 != c41769JnE.A05 || this.A07 != c41769JnE.A07 || this.A06 != c41769JnE.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((((((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A04), this.A05), this.A07), this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadPreviewData(backgroundImageUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", foregroundImageUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", videoIntroUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", audioIntroUrl=");
        sbA0k.append(this.A00);
        sbA0k.append(", canPlayIntroMedia=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldFadeInIntroVideo=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldPlayAudioAndVideo=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldMuteVideoRegardlessOfSystemVolume=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }

    public C41769JnE(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A00 = str4;
        this.A04 = z;
        this.A05 = z2;
        this.A07 = z3;
        this.A06 = z4;
    }
}
