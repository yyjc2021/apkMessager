package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class P6K extends MediaEffect {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public C51764P1g A07;
    public String A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                P6K p6k = (P6K) obj;
                if (!C24750yX.areEqual(this.A08, p6k.A08) || !AbstractC18580mU.A00(this.A06, p6k.A06) || !AbstractC18580mU.A00(this.A04, p6k.A04) || !AbstractC18580mU.A00(this.A00, p6k.A00) || !AbstractC18580mU.A00(this.A01, p6k.A01) || !AbstractC18580mU.A00(this.A05, p6k.A05) || !AbstractC18580mU.A00(this.A02, p6k.A02) || !AbstractC18580mU.A00(this.A03, p6k.A03) || this.A09 != p6k.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC93734aB.A03(this.A08), this.A06), this.A04), this.A00), this.A01), this.A05), this.A02), this.A03) + AbstractC56782gY.A02(this.A09);
    }
}
