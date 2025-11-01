package p000X;

import android.view.View;

/* renamed from: X.98V, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C98V extends C0JW {
    public final C186298pl A00;
    public final Float A01;
    public final Float A02;
    public final Float A03;
    public final Float A04;
    public final Float A05;
    public final boolean A06;
    public final boolean A07;

    public C98V(C186298pl c186298pl, Float f, Float f2, Float f3, Float f4, Float f5, boolean z, boolean z2) {
        this.A04 = f;
        this.A05 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A01 = f5;
        this.A00 = c186298pl;
        this.A07 = z;
        this.A06 = z2;
    }

    public static final void A00(View view, C98V c98v, boolean z) {
        Float f = c98v.A04;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (z) {
                fFloatValue = 0.0f;
            }
            view.setTranslationX(fFloatValue);
        }
        Float f2 = c98v.A05;
        if (f2 != null) {
            view.setTranslationY(z ? 0.0f : f2.floatValue());
        }
        Float f3 = c98v.A02;
        if (f3 != null) {
            float fFloatValue2 = f3.floatValue();
            if (z) {
                fFloatValue2 = 1.0f;
            }
            view.setScaleX(fFloatValue2);
        }
        Float f4 = c98v.A03;
        if (f4 != null) {
            float fFloatValue3 = f4.floatValue();
            if (z) {
                fFloatValue3 = 1.0f;
            }
            view.setScaleY(fFloatValue3);
        }
        Float f5 = c98v.A01;
        if (f5 != null) {
            view.setAlpha(z ? 1.0f : f5.floatValue());
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C98V) {
                C98V c98v = (C98V) obj;
                if (!C24750yX.areEqual(this.A04, c98v.A04) || !C24750yX.areEqual(this.A05, c98v.A05) || !C24750yX.areEqual(this.A02, c98v.A02) || !C24750yX.areEqual(this.A03, c98v.A03) || !C24750yX.areEqual(this.A01, c98v.A01) || !C24750yX.areEqual(this.A00, c98v.A00) || this.A07 != c98v.A07 || this.A06 != c98v.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(((((((((((AnonymousClass001.A00(this.A04) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A07), this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridItemAnimation(translationX=");
        sbA0k.append(this.A04);
        sbA0k.append(", translationY=");
        sbA0k.append(this.A05);
        sbA0k.append(", scaleX=");
        sbA0k.append(this.A02);
        sbA0k.append(", scaleY=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC56223RyW.A00(17));
        sbA0k.append(this.A01);
        sbA0k.append(", option=");
        sbA0k.append(this.A00);
        sbA0k.append(", existsBefore=");
        sbA0k.append(this.A07);
        sbA0k.append(", existsAfter=");
        sbA0k.append(this.A06);
        return C18P.A0o(sbA0k);
    }
}
