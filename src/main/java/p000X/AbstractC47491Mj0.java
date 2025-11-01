package p000X;

import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.Mj0 */
/* loaded from: classes9.dex */
public abstract class AbstractC47491Mj0 {
    public static final C0HY A00;

    static {
        C0HX c0hx = new C0HX();
        c0hx.A04 = true;
        c0hx.A02 = true;
        c0hx.A03 = true;
        c0hx.A01(".*", ".*", "/");
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(1);
        try {
            Pattern patternCompile = Pattern.compile("^__fbs.*");
            C24750yX.A0F(patternCompile);
            arrayListA0u2.add(patternCompile);
            arrayListA0u2.add(AbstractC36436HSr.A0r(".*"));
        } catch (PatternSyntaxException unused) {
        }
        arrayListA0u.add(arrayListA0u2);
        c0hx.A00 = arrayListA0u;
        A00 = c0hx.A00();
    }
}
