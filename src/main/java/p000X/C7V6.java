package p000X;

import java.util.Locale;

/* renamed from: X.7V6, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7V6 {
    public static final EnumC131616Hn A00(String str) {
        if (str != null) {
            for (EnumC131616Hn enumC131616Hn : EnumC131616Hn.values()) {
                String string = enumC131616Hn.toString();
                Locale locale = Locale.getDefault();
                C24750yX.A0C(locale);
                if (C24750yX.areEqual(string, AbstractC93734aB.A1B(locale, str))) {
                    return enumC131616Hn;
                }
            }
        }
        return EnumC131616Hn.A22;
    }
}
