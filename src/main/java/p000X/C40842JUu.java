package p000X;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import redex.C$StoreFenceHelper;

/* renamed from: X.JUu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40842JUu {
    public final void A00(SpannableStringBuilder spannableStringBuilder, L02 l02, C118825ig c118825ig, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z) {
        int length;
        int i15;
        int iA00;
        boolean zA1W = AbstractC93744aC.A1W(c118825ig);
        try {
            C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(charSequence, i, i2);
            i15 = c40924JYdA01.A01;
            length = i15 + c40924JYdA01.A00;
        } catch (J08 unused) {
            length = spannableStringBuilder.length();
            i15 = 0;
        }
        if (l02.getString(i3) != null || l02.getString(i4) != null) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(l02.Af3(c118825ig, i3, i4, AbstractC22353AkE.A03(c118825ig.A00, EnumC41571rt.A06))), i15, length, zA1W ? 1 : 0);
        }
        if (l02.getString(i5) != null || l02.getString(i6) != null) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(l02.Af3(c118825ig, i5, i6, C41601rw.A02.A02(c118825ig.A00))), i15, length, zA1W ? 1 : 0);
        }
        float fAp7 = l02.Ap7(i7, 0.0f);
        DisplayMetrics displayMetrics = AbstractC41182JdW.A00;
        if (fAp7 != 0.0f) {
            float fApplyDimension = TypedValue.applyDimension(2, fAp7, AbstractC41182JdW.A00);
            if (fApplyDimension <= 0.0f || fApplyDimension >= 1.0f) {
                iA00 = C27L.A00(fApplyDimension);
                if (iA00 != 0) {
                }
            } else {
                iA00 = 1;
            }
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA00), i15, length, zA1W ? 1 : 0);
        }
        if (l02.BLy(i8) != null) {
            Typeface typefaceA00 = AbstractC41841JqM.A00(l02, i8);
            C37197HkF c37197HkF = new C37197HkF("roboto");
            c37197HkF.A00 = typefaceA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(c37197HkF, i15, length, zA1W ? 1 : 0);
        }
        if (l02.getBoolean(i9, zA1W)) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i15, length, zA1W ? 1 : 0);
        }
        if (l02.getBoolean(i10, zA1W)) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i15, length, zA1W ? 1 : 0);
        }
        if (l02.getBoolean(i11, zA1W)) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i15, length, zA1W ? 1 : 0);
        }
        if (l02.getBoolean(58, zA1W)) {
            int iAf3 = l02.Af3(c118825ig, 59, 63, C41601rw.A02.A02(c118825ig.A00));
            C37185Hk3 c37185Hk3 = new C37185Hk3();
            c37185Hk3.A00 = iAf3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(c37185Hk3, i15, length, zA1W ? 1 : 0);
        }
        L02 l02B0l = l02.B0l(i12);
        if (l02B0l != null) {
            String strBGC = l02.BGC(i13, null);
            String strBGC2 = l02.BGC(i14, null);
            if (z) {
                return;
            }
            AbstractC41993JtO abstractC41993JtOA04 = C36597Ha8.A04(l02B0l, c118825ig);
            spannableStringBuilder.setSpan((strBGC == null && strBGC2 == null) ? new C37176Hju(abstractC41993JtOA04, 4) : new C39250IkU(abstractC41993JtOA04, strBGC, strBGC2), i15, length, zA1W ? 1 : 0);
        }
    }
}
