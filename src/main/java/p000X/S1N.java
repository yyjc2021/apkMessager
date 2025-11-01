package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S1N extends AGS implements InterfaceC22219Ahw {
    public final Drawable A00;
    public final Drawable A01;
    public final Drawable A02;
    public final ImageView.ScaleType A03;
    public final Integer A04;
    public final boolean A05;
    public final int A06;
    public final int A07;
    public final Integer A08;
    public final Integer A09;
    public final Function1 A0A;
    public final boolean A0B;

    public S1N(Drawable drawable, Drawable drawable2, Drawable drawable3, ImageView.ScaleType scaleType, Integer num, Integer num2, Integer num3, Function1 function1, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(function1, 4);
        this.A07 = i;
        this.A02 = drawable;
        this.A00 = drawable2;
        this.A0A = function1;
        this.A06 = i2;
        this.A09 = num;
        this.A04 = num2;
        this.A01 = drawable3;
        this.A08 = num3;
        this.A03 = scaleType;
        this.A0B = z;
        this.A05 = z2;
    }

    @Override // p000X.AGS
    public int A00() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Function1 Aat() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Integer Ak4() {
        return this.A08;
    }

    @Override // p000X.InterfaceC22219Ahw
    public boolean Alr() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Integer Alw() {
        return this.A09;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Drawable Alx() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S1N) {
                S1N s1n = (S1N) obj;
                if (this.A07 != s1n.A07 || !C24750yX.areEqual(this.A02, s1n.A02) || !C24750yX.areEqual(this.A00, s1n.A00) || !C24750yX.areEqual(this.A0A, s1n.A0A) || this.A06 != s1n.A06 || !C24750yX.areEqual(this.A09, s1n.A09) || !C24750yX.areEqual(this.A04, s1n.A04) || !C24750yX.areEqual(this.A01, s1n.A01) || !C24750yX.areEqual(this.A08, s1n.A08) || this.A03 != s1n.A03 || this.A0B != s1n.A0B || this.A05 != s1n.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A01, (((((AnonymousClass002.A03(this.A0A, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, this.A07 * 31))) + this.A06) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AbstractC93734aB.A02(this.A03)) * 31 * 31 * 31 * 31 * 31, this.A0B) + AbstractC56782gY.A00()) * 31, this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CheckableButtonModel(viewId=");
        sbA0k.append(this.A07);
        sbA0k.append(", enabledDrawable=");
        sbA0k.append(this.A02);
        sbA0k.append(", disabledDrawable=");
        sbA0k.append(this.A00);
        sbA0k.append(", backgroundDrawableProvider=");
        sbA0k.append(this.A0A);
        sbA0k.append(", label=");
        sbA0k.append(this.A06);
        sbA0k.append(", enabledAccessibilityDescription=");
        sbA0k.append(this.A09);
        sbA0k.append(", enabledAndCheckedAccessibilityDescription=");
        sbA0k.append(this.A04);
        sbA0k.append(", enabledAndCheckedDrawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", disabledAccessibilityDescription=");
        sbA0k.append(this.A08);
        sbA0k.append(", scaleType=");
        boolean zA1F = AbstractC56226RyZ.A1F(this.A03, sbA0k);
        sbA0k.append(this.A0B);
        sbA0k.append(", overrideAccessibilityHint=");
        sbA0k.append(zA1F);
        sbA0k.append(", isPrivacyAware=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
