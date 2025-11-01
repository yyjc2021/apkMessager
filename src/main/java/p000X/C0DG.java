package p000X;

import android.graphics.Color;
import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0DG, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DG {
    public static final Pattern A00;

    public static final int A02(String str) {
        try {
            if (!A05(str) && !C24750yX.A0W("#", 1, str)) {
                str = AbstractC10760Rg.A0N(str, '#');
            }
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static final String A04(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = A00.matcher(str);
        if (matcher.matches()) {
            return AbstractC10760Rg.A0x(matcher.group(2), matcher.group(3), matcher.group(4), matcher.group(1));
        }
        return null;
    }

    static {
        Pattern patternCompile = Pattern.compile("^([a-fA-F0-9]{2})([a-fA-F0-9]{2})([a-fA-F0-9]{2})([a-fA-F0-9]{2})$");
        C24750yX.A0C(patternCompile);
        A00 = patternCompile;
    }

    public static final int A03(String str, int i) {
        if (str == null || str.length() == 0) {
            return i;
        }
        try {
            if (str.charAt(0) != '#') {
                str = AbstractC10760Rg.A0N(str, '#');
            }
            i = Color.parseColor(str);
            return i;
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("ColorUtil", "color", e);
            return i;
        }
    }

    @NeverInline
    public static final int A00(int i, float f) {
        return AbstractC43351vP.A06(i, Math.round(Color.alpha(i) * f));
    }

    public static final int A01(int i, int i2) {
        float fAlpha = Color.alpha(i) / 255.0f;
        float f = 1.0f - fAlpha;
        return Color.rgb((int) ((Color.red(i2) * f) + (Color.red(i) * fAlpha)), (int) ((Color.green(i2) * f) + (Color.green(i) * fAlpha)), (int) ((f * Color.blue(i2)) + (fAlpha * Color.blue(i))));
    }

    public static boolean A05(CharSequence charSequence) {
        return AbstractC29281Ij.A09(charSequence);
    }
}
