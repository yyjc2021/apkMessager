package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.facebook.orca.R$drawable.C01892;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jrr */
/* loaded from: classes8.dex */
public abstract class AbstractC41926Jrr {
    public static final SpannableStringBuilder A00(NG9 ng9, String str, int i) {
        String strGroup;
        C24750yX.A0G(ng9, 0);
        if (str == null) {
            str = C18N.A0t(ng9.A00, i);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Matcher matcher = Pattern.compile("\\[(.*?)\\]\\((.*?)\\)").matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            String strA05 = C24750yX.A05(str, iEnd, matcher.start());
            String strGroup2 = matcher.group(1);
            if (strGroup2 != null && (strGroup = matcher.group(2)) != null) {
                spannableStringBuilder.append((CharSequence) strA05);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) strGroup2);
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.setSpan(new EOI(strGroup, ng9, 0), length, length2, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(JV7.A00(ng9.A0G, EnumC41571rt.A0B)), length, length2, 33);
                iEnd = matcher.end();
            }
        }
        spannableStringBuilder.append((CharSequence) AbstractC93734aB.A18(str, iEnd));
        return spannableStringBuilder;
    }

    public static final IFH A01(NG9 ng9, C41681s6 c41681s6, Integer num, Function0 function0, int i, long j, long j2) {
        return new IFH(A03(ng9, c41681s6, num, function0, 0.0f, i, j, j2), j, j2);
    }

    public static final C49302Fg A02(NG9 ng9, C41681s6 c41681s6, long j, boolean z) {
        int i;
        EnumC41571rt enumC41571rt;
        C24750yX.A0G(ng9, 0);
        JV7 jv7 = ng9.A0G;
        if (z) {
            i = C01892.fb_ic_circle_2_filled_24;
            enumC41571rt = EnumC41571rt.A01;
        } else {
            i = C01892.fb_ic_circle_outline_24;
            enumC41571rt = EnumC41571rt.A1x;
        }
        return A03(ng9, c41681s6, Integer.valueOf(JV7.A00(jv7, enumC41571rt)), null, 0.0f, i, j, j);
    }

    public static final C49302Fg A03(NG9 ng9, C41681s6 c41681s6, Integer num, Function0 function0, float f, int i, long j, long j2) {
        C24750yX.A0G(ng9, 0);
        Drawable drawable = ng9.A00.getDrawable(i);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        int iA00 = C2H6.A00(c41731sB, j);
        int iA002 = C2H6.A00(c41731sB, j2);
        if (drawable != null) {
            drawable.setBounds(0, 0, iA00, iA002);
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (drawable != null) {
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iIntValue);
            }
        }
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
        c49312FhA0g.A1J(iA00);
        c49312FhA0g.A19(iA002);
        c49312FhA0g.A0j(f);
        if (function0 != null) {
            c49312FhA0g.A1a(AbstractC165607oQ.A0b(new C43985Koc(function0, 38)));
            AbstractC165607oQ.A1M(c49312FhA0g);
        }
        return c49312FhA0g.A2N();
    }
}
