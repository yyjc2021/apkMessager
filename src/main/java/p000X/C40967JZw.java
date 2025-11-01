package p000X;

/* renamed from: X.JZw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40967JZw {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final KKR A07;
    public final AbstractC40092J0g A08;
    public final InterfaceC44797L6b A09;
    public final InterfaceC44798L6c A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;

    public C40967JZw(KKR kkr, AbstractC40092J0g abstractC40092J0g, InterfaceC44797L6b interfaceC44797L6b, InterfaceC44798L6c interfaceC44798L6c, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, float f, int i, int i2, int i3, int i4, int i5, int i6) {
        C24750yX.A0G(num5, 8);
        this.A0A = interfaceC44798L6c;
        this.A0G = num;
        this.A0F = num2;
        this.A0E = num3;
        this.A0D = num4;
        this.A03 = i;
        this.A0B = num6;
        this.A02 = i2;
        this.A01 = i3;
        this.A0C = num7;
        this.A05 = i4;
        this.A04 = i5;
        this.A08 = abstractC40092J0g;
        this.A06 = i6;
        this.A09 = interfaceC44797L6b;
        this.A07 = kkr;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40967JZw) {
                C40967JZw c40967JZw = (C40967JZw) obj;
                if (!C24750yX.areEqual(this.A0A, c40967JZw.A0A) || !C24750yX.areEqual(this.A0G, c40967JZw.A0G) || !C24750yX.areEqual(this.A0F, c40967JZw.A0F) || !C24750yX.areEqual(this.A0E, c40967JZw.A0E) || !C24750yX.areEqual(this.A0D, c40967JZw.A0D) || this.A03 != c40967JZw.A03 || !C24750yX.areEqual(this.A0B, c40967JZw.A0B) || this.A02 != c40967JZw.A02 || this.A01 != c40967JZw.A01 || !C24750yX.areEqual(this.A0C, c40967JZw.A0C) || this.A05 != c40967JZw.A05 || this.A04 != c40967JZw.A04 || !C24750yX.areEqual(this.A08, c40967JZw.A08) || this.A06 != c40967JZw.A06 || !C24750yX.areEqual(this.A09, c40967JZw.A09) || !C24750yX.areEqual(this.A07, c40967JZw.A07) || Float.compare(this.A00, c40967JZw.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B((AnonymousClass002.A03(this.A09, (AnonymousClass002.A03(this.A08, (((((((((((((((((((((((((((C18N.A06(this.A0A) + 1) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + AnonymousClass001.A00(null)) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) - 766850501) * 31) + this.A03) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + this.A02) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + this.A05) * 31) + this.A04) * 31) + this.A06) * 31) + AbstractC93734aB.A02(this.A07)) * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ButtonStyleValues(textVariant=");
        sbA0k.append(this.A0A);
        sbA0k.append(", textMaxLines=");
        sbA0k.append(1);
        sbA0k.append(", textCapSpacingDp=");
        sbA0k.append(this.A0G);
        sbA0k.append(", textBaselineSpacingDp=");
        sbA0k.append(this.A0F);
        sbA0k.append(", startIconVariant=");
        sbA0k.append((Object) null);
        sbA0k.append(", startIconSizeDp=");
        sbA0k.append(this.A0E);
        sbA0k.append(", startIconMarginEndDp=");
        sbA0k.append(this.A0D);
        sbA0k.append(", startIconAlignment=");
        sbA0k.append("CENTERED_WITH_TEXT");
        sbA0k.append(", heightDp=");
        sbA0k.append(this.A03);
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A0B);
        sbA0k.append(", cornerRadiusDp=");
        sbA0k.append(this.A02);
        sbA0k.append(", borderWidthDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", borderColor=");
        sbA0k.append(this.A0C);
        sbA0k.append(", paddingStartDp=");
        sbA0k.append(this.A05);
        sbA0k.append(", paddingEndDp=");
        sbA0k.append(this.A04);
        sbA0k.append(", widthMode=");
        sbA0k.append(this.A08);
        sbA0k.append(", touchExpansionDp=");
        sbA0k.append(this.A06);
        sbA0k.append(", pressedStateVariant=");
        sbA0k.append(this.A09);
        sbA0k.append(", loadingSpinnerVariant=");
        sbA0k.append(this.A07);
        sbA0k.append(", disabledAlpha=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
