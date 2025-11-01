package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6X extends MediaEffect {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public C51764P1g A05;
    public boolean A06;
    public boolean A07;

    public P6X(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2) {
        this.A01 = f;
        this.A04 = f2;
        this.A03 = f3;
        this.A02 = f4;
        this.A06 = z;
        this.A07 = z2;
        this.A00 = f5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.LayoutMediaEffect");
                P6X p6x = (P6X) obj;
                if (!AbstractC18580mU.A00(this.A01, p6x.A01) || !AbstractC18580mU.A00(this.A04, p6x.A04) || !AbstractC18580mU.A00(this.A03, p6x.A03) || !AbstractC18580mU.A00(this.A02, p6x.A02) || this.A06 != p6x.A06 || this.A07 != p6x.A07 || this.A00 != p6x.A00 || !C24750yX.areEqual(super.A01, ((MediaEffect) p6x).A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.A01), Float.valueOf(this.A04), Float.valueOf(this.A03), Float.valueOf(this.A02), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), Float.valueOf(this.A00)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LayoutMediaEffect(leftPercentage=");
        sbA0k.append(this.A01);
        sbA0k.append(", topPercentage=");
        sbA0k.append(this.A04);
        sbA0k.append(", scale=");
        sbA0k.append(this.A03);
        sbA0k.append(", rotation=");
        sbA0k.append(this.A02);
        sbA0k.append(", hflip=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC165597oP.A00(115));
        sbA0k.append(this.A07);
        sbA0k.append(", baseScale=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public P6X() {
        this(0.0f, 0.0f, 1.0f, 0.0f, 1.0f, false, true);
    }
}
