package p000X;

import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;

/* renamed from: X.53F */
/* loaded from: classes4.dex */
public final class C53F extends HTG {
    public static C53F A0P;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final ColorFilter A05;
    public final PointF A06;
    public final PointF A07;
    public final Drawable A08;
    public final Drawable A09;
    public final Drawable A0A;
    public final Drawable A0B;
    public final Drawable A0C;
    public final InterfaceC84623wX A0D;
    public final InterfaceC84623wX A0E;
    public final InterfaceC84623wX A0F;
    public final InterfaceC162187iK A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;

    static {
        C53G c53g = new C53G();
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A02;
        c53g.A0E = interfaceC84623wX;
        c53g.A0F = interfaceC84623wX;
        c53g.A0D = interfaceC84623wX;
        ((J4C) c53g).A00 = EnumC49262Fc.A02;
        A0P = new C53F(c53g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C53F(C53G c53g) {
        super(c53g);
        C24750yX.A0G(c53g, 1);
        this.A0I = c53g.A0I;
        this.A03 = c53g.A03;
        this.A0B = c53g.A0B;
        this.A0E = c53g.A0E;
        this.A07 = c53g.A07;
        this.A0O = c53g.A0M;
        this.A04 = c53g.A04;
        this.A0C = c53g.A0C;
        this.A0F = c53g.A0F;
        this.A0H = c53g.A0H;
        this.A00 = c53g.A00;
        this.A0D = c53g.A0D;
        this.A06 = c53g.A06;
        this.A09 = c53g.A09;
        this.A0N = c53g.A0L;
        this.A05 = c53g.A05;
        this.A02 = c53g.A02;
        this.A0A = c53g.A0A;
        this.A08 = c53g.A08;
        this.A0M = c53g.A0O;
        this.A01 = c53g.A01;
        this.A0J = c53g.A0J;
        this.A0L = c53g.A0N;
        this.A0K = c53g.A0K;
        this.A0G = c53g.A0G;
    }

    @Override // p000X.HTG
    public C82733sb A02() {
        C82733sb c82733sbA02 = super.A02();
        C82733sb.A00(c82733sbA02, this.A0I, "placeholderColor");
        C82733sb.A00(c82733sbA02, String.valueOf(this.A03), "placeholderRes");
        C82733sb.A00(c82733sbA02, this.A0B, "placeholderDrawable");
        C82733sb.A00(c82733sbA02, this.A0E, "placeholderScaleType");
        C82733sb.A00(c82733sbA02, this.A07, "placeholderFocusPoint");
        c82733sbA02.A01("placeholderApplyRoundingOptions", this.A0O);
        C82733sb.A00(c82733sbA02, String.valueOf(this.A04), "progressRes");
        C82733sb.A00(c82733sbA02, this.A0C, "progressDrawable");
        C82733sb.A00(c82733sbA02, this.A0F, "progressScaleType");
        C82733sb.A00(c82733sbA02, this.A0H, "errorColor");
        C82733sb.A00(c82733sbA02, String.valueOf(this.A00), "errorRes");
        C82733sb.A00(c82733sbA02, this.A0D, "errorScaleType");
        C82733sb.A00(c82733sbA02, this.A06, "errorFocusPoint");
        C82733sb.A00(c82733sbA02, this.A09, "errorDrawable");
        c82733sbA02.A01("errorApplyRoundingOptions", this.A0N);
        C82733sb.A00(c82733sbA02, this.A05, "actualImageColorFilter");
        C82733sb.A00(c82733sbA02, String.valueOf(this.A02), "overlayRes");
        C82733sb.A00(c82733sbA02, this.A0A, "overlayDrawable");
        C82733sb.A00(c82733sbA02, this.A08, "backgroundDrawable");
        c82733sbA02.A01("resizeToViewport", this.A0M);
        c82733sbA02.A01("autoPlay", this.A0J);
        c82733sbA02.A01("autoStop", this.A0K);
        c82733sbA02.A01("mPerfMediaRemountInstrumentationFix", false);
        C82733sb.A00(c82733sbA02, String.valueOf(this.A01), "fadeDurationMs");
        C82733sb.A00(c82733sbA02, this.A0G, "customDrawableFactory");
        return c82733sbA02;
    }

    @Override // p000X.HTG
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        C53F c53f = (C53F) obj;
        if (!C24750yX.areEqual(this.A0I, c53f.A0I) || this.A03 != c53f.A03 || !AbstractC54002ao.A01(this.A0B, c53f.A0B) || !AbstractC54002ao.A01(this.A0E, c53f.A0E) || !AbstractC54002ao.A01(this.A07, c53f.A07) || this.A0O != c53f.A0O || !C24750yX.areEqual(this.A0H, c53f.A0H) || this.A00 != c53f.A00 || !AbstractC54002ao.A01(this.A0D, c53f.A0D) || !AbstractC54002ao.A01(this.A06, c53f.A06) || this.A0N != c53f.A0N || this.A02 != c53f.A02 || !AbstractC54002ao.A01(this.A0A, c53f.A0A)) {
            return false;
        }
        Drawable drawable = this.A09;
        Drawable drawable2 = c53f.A09;
        if (AbstractC54002ao.A01(drawable, drawable2) && this.A04 == c53f.A04 && this.A0C == c53f.A0C && this.A0F == c53f.A0F && AbstractC54002ao.A01(this.A05, c53f.A05) && this.A0M == c53f.A0M && this.A01 == c53f.A01 && this.A0J == c53f.A0J && this.A0K == c53f.A0K && AbstractC54002ao.A01(this.A0G, c53f.A0G) && drawable == drawable2) {
            return A03(c53f);
        }
        return false;
    }

    @Override // p000X.HTG, p000X.HTH
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Integer num = this.A0I;
        int iIntValue = (((iHashCode + (num != null ? num.intValue() : 0)) * 31) + this.A03) * 31;
        Drawable drawable = this.A0B;
        int iHashCode2 = (iIntValue + (drawable != null ? drawable.hashCode() : 0)) * 31;
        InterfaceC84623wX interfaceC84623wX = this.A0E;
        int iHashCode3 = (iHashCode2 + (interfaceC84623wX != null ? interfaceC84623wX.hashCode() : 0)) * 31;
        PointF pointF = this.A07;
        int iHashCode4 = (((iHashCode3 + (pointF != null ? pointF.hashCode() : 0)) * 31) + (this.A0O ? 1 : 0)) * 31;
        Integer num2 = this.A0H;
        int iIntValue2 = (((iHashCode4 + (num2 != null ? num2.intValue() : 0)) * 31) + this.A00) * 31;
        InterfaceC84623wX interfaceC84623wX2 = this.A0D;
        int iHashCode5 = (iIntValue2 + (interfaceC84623wX2 != null ? interfaceC84623wX2.hashCode() : 0)) * 31;
        PointF pointF2 = this.A06;
        int iHashCode6 = (iHashCode5 + (pointF2 != null ? pointF2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.A09;
        int iHashCode7 = (((((iHashCode6 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + (this.A0N ? 1 : 0)) * 31) + this.A02) * 31;
        Drawable drawable3 = this.A0A;
        int iHashCode8 = (iHashCode7 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31;
        Drawable drawable4 = this.A08;
        int iHashCode9 = (iHashCode8 + (drawable4 != null ? drawable4.hashCode() : 0)) * 31;
        Drawable drawable5 = this.A0C;
        int iHashCode10 = (iHashCode9 + (drawable5 != null ? drawable5.hashCode() : 0)) * 31;
        InterfaceC84623wX interfaceC84623wX3 = this.A0F;
        int iHashCode11 = (iHashCode10 + (interfaceC84623wX3 != null ? interfaceC84623wX3.hashCode() : 0)) * 31;
        ColorFilter colorFilter = this.A05;
        int iHashCode12 = (((((((((((iHashCode11 + (colorFilter != null ? colorFilter.hashCode() : 0)) * 31) + (this.A0M ? 1 : 0)) * 31) + this.A01) * 31) + (this.A0J ? 1 : 0)) * 31) + (this.A0K ? 1 : 0)) * 31 * 31) + this.A04) * 31;
        InterfaceC162187iK interfaceC162187iK = this.A0G;
        return iHashCode12 + (interfaceC162187iK != null ? interfaceC162187iK.hashCode() : 0);
    }

    @Override // p000X.HTG
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImageOptions{");
        sbA0k.append(A02());
        return AnonymousClass001.A0f(sbA0k);
    }
}
