package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;

/* loaded from: classes8.dex */
public abstract class JFO {
    public static SpannableString A00(Resources resources, InterfaceC187048r6 interfaceC187048r6, JQK jqk, Integer num, String str, String str2, boolean z) {
        C0DK c0dk = new C0DK(resources, new SpannableStringBuilder());
        c0dk.A03(str);
        c0dk.A03(" ");
        C37179Hjx c37179Hjx = new C37179Hjx(resources, interfaceC187048r6, jqk, num, z);
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(str2);
        spannableStringA0d.setSpan(c37179Hjx, 0, spannableStringA0d.length(), 33);
        c0dk.A03(spannableStringA0d);
        return c0dk.A00();
    }
}
