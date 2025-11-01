package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class P6R extends MediaEffect {
    public float A01 = 0.0f;
    public float A02 = 0.0f;
    public float A04 = 1.0f;
    public float A03 = 0.0f;
    public float A00 = 0.0f;
    public boolean A05 = false;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.CropMediaEffect");
                P6R p6r = (P6R) obj;
                if (!AbstractC18580mU.A00(this.A01, p6r.A01) || !AbstractC18580mU.A00(this.A02, p6r.A02) || !AbstractC18580mU.A00(this.A04, p6r.A04) || !AbstractC18580mU.A00(this.A03, p6r.A03) || !AbstractC18580mU.A00(this.A00, p6r.A00) || this.A05 != p6r.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A01) * 31, this.A02), this.A04), this.A03), this.A00) + AbstractC56782gY.A02(this.A05);
    }
}
