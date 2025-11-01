package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC127215z2 {
    public static final SpannableStringBuilder A00(MigColorScheme migColorScheme, Integer num, String str, int i, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(migColorScheme, 3);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iB7S = z2 ? migColorScheme.B7S() : migColorScheme.BCP();
        if (z) {
            char[] chars = Character.toChars(127348);
            C24750yX.A0C(chars);
            spannableStringBuilder.append((CharSequence) AbstractC10760Rg.A0N(new String(chars), ' '));
            if (num != null) {
                iB7S = num.intValue();
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iB7S);
            int length = str.length();
            spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i - 2, true), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }
}
