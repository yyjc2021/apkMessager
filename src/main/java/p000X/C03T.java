package p000X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.03T, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C03T {
    public static final Map A00 = new ConcurrentHashMap();

    public static String A00(Class cls) {
        String name;
        try {
            name = (String) cls.getDeclaredField("__redex_internal_original_name").get(cls);
        } catch (NoSuchFieldException unused) {
            name = cls.getName();
        } catch (Exception e) {
            throw new Error(e);
        }
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return name;
        }
        if (iLastIndexOf == name.length()) {
            throw new Error(AbstractC10760Rg.A0k("Unexpected string ", name, " in __redex_internal_original_name"));
        }
        try {
            return name.substring(iLastIndexOf + 1);
        } catch (Exception e2) {
            throw new Error(e2);
        }
    }
}
