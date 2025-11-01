package p000X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;

/* renamed from: X.FpU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33429FpU {
    public static final SpannableStringBuilder A00(CharSequence... charSequenceArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = charSequenceArr.length;
        int i = 0;
        while (i < length) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append((Object) charSequenceArr[i]);
            SpannableString spannableString = new SpannableString(AnonymousClass001.A0e(i < length + (-1) ? "\n" : "", sbA0k));
            spannableString.setSpan(new BulletSpan(16), 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            i++;
        }
        return spannableStringBuilder;
    }
}
