package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class JB0 {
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
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public InterfaceC44798L6c A0K;
    public InterfaceC44798L6c A0L;
    public InterfaceC44798L6c A0M;
    public InterfaceC44798L6c A0N;
    public JZ0 A0O;
    public JZ0 A0P;
    public JZ0 A0Q;
    public InterfaceC44489KxW A0R;
    public InterfaceC44489KxW A0S;
    public Integer A0T;
    public Integer A0U;
    public Integer A0V;
    public Integer A0W;
    public Integer A0X;
    public Integer A0Y;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JB0) {
                JB0 jb0 = (JB0) obj;
                if (!C24750yX.areEqual(this.A0M, jb0.A0M) || !C24750yX.areEqual(this.A0K, jb0.A0K) || this.A0A != jb0.A0A || !C24750yX.areEqual(this.A0V, jb0.A0V) || this.A01 != jb0.A01 || !C24750yX.areEqual(this.A0U, jb0.A0U) || !C24750yX.areEqual(this.A0N, jb0.A0N) || this.A0D != jb0.A0D || this.A0C != jb0.A0C || this.A0E != jb0.A0E || this.A0W != jb0.A0W || this.A0Y != jb0.A0Y || !C24750yX.areEqual(this.A0L, jb0.A0L) || this.A06 != jb0.A06 || this.A05 != jb0.A05 || this.A07 != jb0.A07 || this.A08 != jb0.A08 || this.A0F != jb0.A0F || this.A0H != jb0.A0H || this.A0I != jb0.A0I || this.A04 != jb0.A04 || this.A00 != jb0.A00 || this.A0B != jb0.A0B || this.A09 != jb0.A09 || !C24750yX.areEqual(this.A0P, jb0.A0P) || this.A0J != jb0.A0J || !C24750yX.areEqual(this.A0Q, jb0.A0Q) || this.A02 != jb0.A02 || !C24750yX.areEqual(this.A0O, jb0.A0O) || !C24750yX.areEqual(this.A0S, jb0.A0S) || this.A0G != jb0.A0G || !C24750yX.areEqual(this.A0R, jb0.A0R) || this.A03 != jb0.A03 || this.A0T != jb0.A0T) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA0C = (((((((((((((AbstractC36435HSq.A0C(AnonymousClass002.A03(this.A0K, C18N.A06(this.A0M)), this.A0A) + AnonymousClass001.A00(this.A0V)) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A0U)) * 31) + AnonymousClass001.A00(this.A0N)) * 31) + this.A0D) * 31) + this.A0C) * 31) + this.A0E) * 31;
        int iIntValue = this.A0W.intValue();
        int iA05 = AbstractC93754aD.A05(iIntValue != 0 ? "EditTextHint" : "FloatingLabel", iIntValue, iA0C);
        Integer num = this.A0Y;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue2 = num.intValue();
            switch (iIntValue2) {
                case 1:
                    str = "Center";
                    break;
                case 2:
                    str = "End";
                    break;
                default:
                    str = "Start";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue2);
        }
        return ((((((((((AnonymousClass002.A03(this.A0O, (AnonymousClass002.A03(this.A0Q, (AnonymousClass002.A03(this.A0P, (((((((((((((((AbstractC36435HSq.A0C((((((((iA05 + iA04) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + this.A06) * 31) + this.A05) * 31, this.A07) + this.A08) * 31) + this.A0F) * 31) + this.A0H) * 31) + this.A0I) * 31) + this.A04) * 31) + this.A00) * 31) + this.A0B) * 31) + this.A09) * 31) + this.A0J) * 31) + this.A02) * 31) + AnonymousClass001.A00(this.A0S)) * 31) + this.A0G) * 31) + AbstractC41127Jcc.A00(this.A0X)) * 31) + AbstractC93734aB.A02(this.A0R)) * 31) + this.A03) * 31) + AbstractC41127Jcc.A00(this.A0T);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextInputStyleValues(inputTextVariant=");
        sbA0k.append(this.A0M);
        sbA0k.append(", disabledInputTextVariant=");
        sbA0k.append(this.A0K);
        sbA0k.append(", inputMaxLines=");
        sbA0k.append(this.A0A);
        sbA0k.append(", inputStaticPrefixLength=");
        sbA0k.append(0);
        sbA0k.append(", hintTextColor=");
        sbA0k.append(this.A0V);
        sbA0k.append(", cursorColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", highlightColor=");
        sbA0k.append(this.A0U);
        sbA0k.append(", labelTextVariant=");
        sbA0k.append(this.A0N);
        sbA0k.append(", labelCapSpacingDp=");
        sbA0k.append(this.A0D);
        sbA0k.append(", labelBaselineSpacingDp=");
        sbA0k.append(this.A0C);
        sbA0k.append(", labelMaxLines=");
        sbA0k.append(this.A0E);
        sbA0k.append(", labelBehaviour=");
        sbA0k.append(this.A0W.intValue() != 0 ? "EditTextHint" : "FloatingLabel");
        sbA0k.append(", textColumnVerticalAlignment=");
        Integer num = this.A0Y;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "Center";
                    break;
                case 2:
                    str = "End";
                    break;
                default:
                    str = "Start";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", floatingLabelTextVariant=");
        sbA0k.append(this.A0L);
        sbA0k.append(", floatingLabelCapSpacingDp=");
        sbA0k.append(this.A06);
        sbA0k.append(", floatingLabelBaselineSpacingDp=");
        sbA0k.append(this.A05);
        sbA0k.append(", floatingLabelMaxLines=");
        sbA0k.append(this.A07);
        sbA0k.append(", floatingLabelStartDp=");
        sbA0k.append(0);
        sbA0k.append(", floatingLabelTopDp=");
        sbA0k.append(this.A08);
        sbA0k.append(", minHeightDp=");
        sbA0k.append(this.A0F);
        sbA0k.append(", startPaddingDp=");
        sbA0k.append(this.A0H);
        sbA0k.append(", topPaddingDp=");
        sbA0k.append(this.A0I);
        sbA0k.append(", endPaddingDp=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomPaddingDp=");
        sbA0k.append(this.A00);
        sbA0k.append(", inputToLabelDp=");
        sbA0k.append(this.A0B);
        sbA0k.append(", focusedBackgroundColor=");
        sbA0k.append(this.A09);
        sbA0k.append(", focusedBorder=");
        sbA0k.append(this.A0P);
        sbA0k.append(", unFocusedBackgroundColor=");
        sbA0k.append(this.A0J);
        sbA0k.append(", unFocusedBorder=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", disabledBackgroundColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", disabledBorder=");
        sbA0k.append(this.A0O);
        sbA0k.append(", startAddOn=");
        sbA0k.append(this.A0S);
        sbA0k.append(", startAddOnEndMarginDp=");
        sbA0k.append(this.A0G);
        sbA0k.append(", startAddOnVerticalAlignment=");
        sbA0k.append(AbstractC41127Jcc.A01(this.A0X));
        sbA0k.append(", endAddOn=");
        sbA0k.append(this.A0R);
        sbA0k.append(", endAddOnStartMarginDp=");
        sbA0k.append(this.A03);
        sbA0k.append(", endAddOnVerticalAlignment=");
        return AbstractC22360AkL.A0t(AbstractC41127Jcc.A01(this.A0T), sbA0k);
    }
}
