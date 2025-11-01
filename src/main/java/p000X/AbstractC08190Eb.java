package p000X;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.0Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08190Eb {
    public static final boolean A00(int i) {
        if (i >= 0) {
            return true;
        }
        Object[] objArrA1a = AnonymousClass001.A1a(i != -2 ? i == -1 ? "MODULE_NAME_ROOT" : "MODULE_NAME_ERROR" : "MODULE_NAME_NON_MODULAR_BUILD", i);
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArrA1a, 2);
        String str = String.format(locale, "Checking index for %s (%d)", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0C(str);
        C18960nH.A0G("AppModuleIndexUtil", str);
        return false;
    }

    public static final boolean A01(String str) {
        if (str == null) {
            return false;
        }
        if (AbstractC066707j.A00(str) >= 0) {
            return true;
        }
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(new Object[]{str}, 1);
        String str2 = String.format(locale, "Checking for valid module for %s", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0C(str2);
        C18960nH.A0G("AppModuleIndexUtil", str2);
        return false;
    }
}
