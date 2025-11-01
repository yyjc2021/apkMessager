package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.JAz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40356JAz {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public InterfaceC44797L6b A0B;
    public InterfaceC44798L6c A0C;
    public InterfaceC44798L6c A0D;
    public InterfaceC44798L6c A0E;
    public Integer A0F;
    public Integer A0G;
    public Integer A0H;
    public Integer A0I;
    public Integer A0J;
    public Integer A0K;
    public Integer A0L;
    public Integer A0M;
    public Integer A0N;
    public Integer A0O;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40356JAz) {
                C40356JAz c40356JAz = (C40356JAz) obj;
                if (!C24750yX.areEqual(this.A0D, c40356JAz.A0D) || !C24750yX.areEqual(this.A0J, c40356JAz.A0J) || !C24750yX.areEqual(this.A0I, c40356JAz.A0I) || this.A05 != c40356JAz.A05 || this.A06 != c40356JAz.A06 || !C24750yX.areEqual(this.A0C, c40356JAz.A0C) || !C24750yX.areEqual(this.A0G, c40356JAz.A0G) || !C24750yX.areEqual(this.A0F, c40356JAz.A0F) || this.A01 != c40356JAz.A01 || !C24750yX.areEqual(this.A0E, c40356JAz.A0E) || !C24750yX.areEqual(this.A0L, c40356JAz.A0L) || !C24750yX.areEqual(this.A0K, c40356JAz.A0K) || this.A0O != c40356JAz.A0O || this.A0N != c40356JAz.A0N || this.A07 != c40356JAz.A07 || this.A09 != c40356JAz.A09 || this.A0A != c40356JAz.A0A || this.A04 != c40356JAz.A04 || this.A02 != c40356JAz.A02 || !C24750yX.areEqual(this.A0B, c40356JAz.A0B) || this.A08 != c40356JAz.A08 || this.A0M != c40356JAz.A0M || this.A03 != c40356JAz.A03 || this.A0H != c40356JAz.A0H || this.A00 != c40356JAz.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iA03 = ((((AnonymousClass002.A03(this.A0E, ((((((AnonymousClass002.A03(this.A0C, ((((((((C18N.A06(this.A0D) * 31) + AnonymousClass001.A00(this.A0J)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + this.A05) * 31) + this.A06) * 31) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + this.A01) * 31) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + AbstractC93734aB.A02(this.A0K)) * 31;
        int iIntValue = this.A0O.intValue();
        switch (iIntValue) {
            case 1:
                str = "CENTER";
                break;
            case 2:
                str = "END";
                break;
            default:
                str = "START";
                break;
        }
        int iA05 = AbstractC93754aD.A05(str, iIntValue, iA03);
        int iIntValue2 = this.A0N.intValue();
        switch (iIntValue2) {
            case 1:
                str2 = "CENTER";
                break;
            case 2:
                str2 = "END";
                break;
            default:
                str2 = "START";
                break;
        }
        return ((((((((AnonymousClass002.A03(this.A0B, (((((((((AbstractC93754aD.A05(str2, iIntValue2, iA05) + this.A07) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A04) * 31) + this.A02) * 31) + this.A08) * 31) + AbstractC41126Jcb.A00(this.A0M)) * 31) + this.A03) * 31) + AbstractC41126Jcb.A00(this.A0H)) * 31) + this.A00;
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ListCellStyleValues(headlineTextVariant=");
        sbA0k.append(this.A0D);
        AbstractC36440HSv.A1R(sbA0k, ", headlineMaxLines=");
        sbA0k.append(", headlineCapSpacingDp=");
        sbA0k.append(this.A0J);
        sbA0k.append(", headlineBaselineSpacingDp=");
        sbA0k.append(this.A0I);
        sbA0k.append(", headlineToBodySpacingDp=");
        sbA0k.append(this.A05);
        sbA0k.append(", headlineToMetaSpacingDp=");
        sbA0k.append(this.A06);
        sbA0k.append(", bodyTextVariant=");
        sbA0k.append(this.A0C);
        AbstractC36440HSv.A1R(sbA0k, ", bodyMaxLines=");
        sbA0k.append(", bodyCapSpacingDp=");
        sbA0k.append(this.A0G);
        sbA0k.append(", bodyBaselineSpacingDp=");
        sbA0k.append(this.A0F);
        sbA0k.append(", bodyToMetaSpacingDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", metaTextVariant=");
        sbA0k.append(this.A0E);
        AbstractC36440HSv.A1R(sbA0k, ", metaMaxLines=");
        sbA0k.append(", metaCapSpacingDp=");
        sbA0k.append(this.A0L);
        sbA0k.append(", metaBaselineSpacingDp=");
        sbA0k.append(this.A0K);
        sbA0k.append(", textColumnVerticalAlignment=");
        Integer num = this.A0O;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "CENTER";
                    break;
                case 2:
                    str = "END";
                    break;
                default:
                    str = "START";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", textColumnHorizontalAlignment=");
        Integer num2 = this.A0N;
        if (num2 != null) {
            switch (num2.intValue()) {
                case 1:
                    str2 = "CENTER";
                    break;
                case 2:
                    str2 = "END";
                    break;
                default:
                    str2 = "START";
                    break;
            }
        } else {
            str2 = StrictModeDI.empty;
        }
        sbA0k.append(str2);
        sbA0k.append(", minHeightDp=");
        sbA0k.append(this.A07);
        sbA0k.append(", startPaddingDp=");
        sbA0k.append(this.A09);
        sbA0k.append(", topPaddingDp=");
        sbA0k.append(this.A0A);
        sbA0k.append(", endPaddingDp=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomPaddingDp=");
        sbA0k.append(this.A02);
        sbA0k.append(", pressedStateVariant=");
        sbA0k.append(this.A0B);
        sbA0k.append(", startAddOnEndMarginDp=");
        sbA0k.append(this.A08);
        sbA0k.append(", startAddOnVerticalAlignment=");
        sbA0k.append(AbstractC41126Jcb.A01(this.A0M));
        sbA0k.append(", endAddOnStartMarginDp=");
        sbA0k.append(this.A03);
        sbA0k.append(", endAddOnVerticalAlignment=");
        sbA0k.append(AbstractC41126Jcb.A01(this.A0H));
        sbA0k.append(", badgeTopMarginDp=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
