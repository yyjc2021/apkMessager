package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.S0b, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56309S0b extends AGS implements InterfaceC22219Ahw {
    public final Drawable A00;
    public final Drawable A01;
    public final ImageView.ScaleType A02;
    public final int A03;
    public final int A04;
    public final Integer A05;
    public final Integer A06;
    public final Function1 A07;

    public C56309S0b(Drawable drawable, Drawable drawable2, ImageView.ScaleType scaleType, Integer num, Integer num2, Function1 function1, int i, int i2) {
        C24750yX.A0G(function1, 4);
        this.A04 = i;
        this.A01 = drawable;
        this.A00 = drawable2;
        this.A07 = function1;
        this.A03 = i2;
        this.A06 = num;
        this.A05 = num2;
        this.A02 = scaleType;
    }

    @Override // p000X.AGS
    public int A00() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Function1 Aat() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Integer Ak4() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22219Ahw
    public boolean Alr() {
        return false;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Integer Alw() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22219Ahw
    public Drawable Alx() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56309S0b) {
                C56309S0b c56309S0b = (C56309S0b) obj;
                if (this.A04 != c56309S0b.A04 || !C24750yX.areEqual(this.A01, c56309S0b.A01) || !C24750yX.areEqual(this.A00, c56309S0b.A00) || !C24750yX.areEqual(this.A07, c56309S0b.A07) || this.A03 != c56309S0b.A03 || !C24750yX.areEqual(this.A06, c56309S0b.A06) || !C24750yX.areEqual(this.A05, c56309S0b.A05) || this.A02 != c56309S0b.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((((AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, this.A04 * 31))) + this.A03) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A02)) * 31 * 31 * 31 * 31 * 31;
        int iA00 = AbstractC56782gY.A00();
        return ((iA03 + iA00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ButtonModel(viewId=");
        sbA0k.append(this.A04);
        sbA0k.append(", enabledDrawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", disabledDrawable=");
        sbA0k.append(this.A00);
        sbA0k.append(", backgroundDrawableProvider=");
        sbA0k.append(this.A07);
        sbA0k.append(", label=");
        sbA0k.append(this.A03);
        sbA0k.append(", enabledAccessibilityDescription=");
        sbA0k.append(this.A06);
        sbA0k.append(", disabledAccessibilityDescription=");
        sbA0k.append(this.A05);
        sbA0k.append(", scaleType=");
        boolean zA1F = AbstractC56226RyZ.A1F(this.A02, sbA0k);
        sbA0k.append(zA1F);
        sbA0k.append(", overrideAccessibilityHint=");
        return AbstractC36440HSv.A0i(sbA0k, zA1F);
    }
}
