package p000X;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;

/* renamed from: X.9mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204099mU {
    public static final SpannableStringBuilder A00(Drawable drawable, CharSequence charSequence, String str) {
        boolean zA0U = C24750yX.A0U(charSequence, str);
        int iA08 = AbstractC18130li.A08(charSequence, str, zA0U ? 1 : 0, zA0U);
        Integer numValueOf = Integer.valueOf(iA08);
        if (iA08 < 0 || numValueOf == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(Spannable.Factory.getInstance().newSpannable(charSequence));
        spannableStringBuilderA0A.setSpan(new C36587HZx(drawable, 2), iA08, str.length() + iA08, 33);
        return spannableStringBuilderA0A;
    }
}
