package com.facebook.common.util;

import java.util.Arrays;
import java.util.Locale;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class StringLocaleUtil {
    public static final String A00(String str, Object... objArr) {
        C24750yX.A0G(str, 0);
        Locale locale = Locale.getDefault();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0C(str2);
        return str2;
    }

    public static final String toLowerCaseLocaleSafe(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C24750yX.A0L(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final String toUpperCaseLocaleSafe(String str) {
        if (str == null) {
            return null;
        }
        Locale locale = Locale.US;
        C24750yX.A0L(locale, "US");
        String upperCase = str.toUpperCase(locale);
        C24750yX.A0L(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
