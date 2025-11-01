package p000X;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.SLw */
/* loaded from: classes11.dex */
public final class C56621SLw extends N3S {
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0153, code lost:
    
        if (r2 != null) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071  */
    @Override // p000X.N3S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC58375TCb A00(NMM nmm) {
        boolean z;
        int iIntValue;
        Number number;
        Bitmap bitmap = (Bitmap) nmm.A0d().A00(SX7.A1F);
        Rect rect = (Rect) nmm.A0d().A00(SX7.A1D);
        Number number2 = (Number) nmm.A0d().A00(SX7.A1J);
        Object objA00 = nmm.A0d().A00(SX7.A1O);
        Integer num = (Integer) nmm.A0d().A00(SX7.A1M);
        Number number3 = (Number) nmm.A0d().A00(SX7.A1N);
        Bitmap bitmap2 = (Bitmap) nmm.A0d().A00(SX7.A1I);
        String strA0y = AbstractC56225RyY.A0y(SX7.A1K, nmm.A0d());
        Number number4 = (Number) nmm.A0d().A00(SX7.A1C);
        if (strA0y != null) {
            z = strA0y.length() == 0;
        }
        if (bitmap == null || rect == null || (number2 != null ? Color.alpha(number2.intValue()) == 0 : bitmap2 == null) || z) {
            SM0 sm0 = new SM0();
            AbstractC58375TCb.A00(this, sm0, nmm);
            return sm0;
        }
        Rect rectA0n = nmm.A0n();
        C24750yX.A0C(rectA0n);
        rectA0n.offset(-rect.left, -rect.top);
        TUl tUl = new TUl();
        tUl.A05 = rectA0n;
        tUl.A03 = bitmap;
        tUl.A08 = num;
        tUl.A04 = bitmap2;
        boolean zA1S = AnonymousClass001.A1S(number2);
        tUl.A0C = zA1S;
        if (zA1S) {
            C24750yX.A0F(number2);
            iIntValue = number2.intValue();
        } else {
            iIntValue = 0;
        }
        tUl.A02 = iIntValue;
        tUl.A0B = objA00 != null;
        tUl.A01 = number3 != null ? number3.floatValue() : 0.0f;
        tUl.A09 = AnonymousClass001.A0x();
        tUl.A00 = number4 != null ? number4.floatValue() : 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TUl.A03(tUl);
        Integer num2 = tUl.A07;
        TUl.A03(tUl);
        Integer num3 = tUl.A06;
        if (num2 != null && num3 != null) {
            int iIntValue2 = num2.intValue();
            if (Color.alpha(iIntValue2) >= 255) {
                int iIntValue3 = num3.intValue();
                if (Color.alpha(iIntValue3) >= 255) {
                    nmm.A0d().A01(SX7.A0D, tUl);
                    double dA01 = AbstractC43351vP.A01(iIntValue2, iIntValue3);
                    if (dA01 < 4.5d) {
                        if (dA01 >= 3.0d) {
                            Number number5 = (Number) nmm.A0d().A00(SX7.A0K);
                            if ((number5 == null || number5.intValue() < 600) && ((number = (Number) nmm.A0d().A00(SX7.A1P)) == null || number.intValue() < 18)) {
                                if (number5 != null) {
                                }
                            }
                        }
                        C56624SLz c56624SLz = new C56624SLz();
                        AbstractC58375TCb.A00(this, c56624SLz, nmm);
                        c56624SLz.A02 = C24750yX.A07("Change the text and/or background color to increase the color contrast.");
                        return c56624SLz;
                    }
                    SM1 sm1 = new SM1();
                    AbstractC58375TCb.A00(this, sm1, nmm);
                    return sm1;
                }
            }
        }
        SM2 sm2 = new SM2();
        AbstractC58375TCb.A00(this, sm2, nmm);
        return sm2;
    }

    @Override // p000X.N3S
    public String A01() {
        return "LOW_TEXT_COLOR_CONTRAST";
    }

    @Override // p000X.N3S
    public List A02() {
        return C24750yX.A07(SUN.TEXT);
    }

    @Override // p000X.N3S
    public Set A03() {
        return new OL2(6);
    }
}
