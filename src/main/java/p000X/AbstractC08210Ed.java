package p000X;

/* renamed from: X.0Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08210Ed {
    public static final C02E A00(String str) {
        for (C02E c02e : C02E.values()) {
            if (!C24750yX.areEqual(c02e.postfix, C02E.A03.postfix)) {
                String str2 = c02e.postfix;
                C24750yX.A0Q(0, str, str2);
                if (str.endsWith(str2)) {
                    return c02e;
                }
            }
        }
        return C02E.A03;
    }
}
