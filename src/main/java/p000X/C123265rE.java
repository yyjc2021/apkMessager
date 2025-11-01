package p000X;

import java.util.List;
import java.util.Locale;

/* renamed from: X.5rE */
/* loaded from: classes4.dex */
public final class C123265rE {
    public final C273418w A00 = C273518x.A00(66086);

    public static final List A00(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        return new C03L(" ").A04(lowerCase, 0);
    }
}
