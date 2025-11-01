package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ClickableSpan;

/* loaded from: classes6.dex */
public abstract class D0T {
    public static SpannableString A00(Context context, ClickableSpan clickableSpan, C49D c49d, int i, int i2) {
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        return A01(resources, clickableSpan, AbstractC480029j.A08(c49d, i), AbstractC480029j.A08(c49d, i2), "[[learn-more-backups]]");
    }

    public static final SpannableString A01(Resources resources, ClickableSpan clickableSpan, String str, String str2, String str3) {
        C24750yX.A0G(clickableSpan, 4);
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(str);
        return AbstractC22359AkK.A0D(c0dk, clickableSpan, str3, str2);
    }
}
