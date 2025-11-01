package p000X;

import java.util.regex.Pattern;

/* renamed from: X.0MZ, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0MZ {
    public static final Pattern A00(String str, String str2) {
        C02M.A05(str, 607049707);
        try {
            Pattern patternCompile = Pattern.compile(str2);
            C24750yX.A0C(patternCompile);
            C02M.A00(648882337);
            return patternCompile;
        } catch (Throwable th) {
            C02M.A00(-1875705960);
            throw th;
        }
    }
}
