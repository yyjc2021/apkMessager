package com.facebook.voltron.runtime;

import android.content.Context;
import p000X.AbstractC10760Rg;
import p000X.C03L;
import p000X.C09U;
import p000X.C0DW;
import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ModuleApkUtil$ModuleResolver {
    public static final C0DW A00(Context context, String str) {
        return new C0DW(A01(context, str), A02(context, str));
    }

    public static final String A01(Context context, String str) {
        String[] strArr = context.getApplicationInfo().splitSourceDirs;
        if (strArr != null) {
            String strA0k = AbstractC10760Rg.A0k("split_", str, ".apk");
            C09U c09u = new C09U(strArr);
            while (c09u.hasNext()) {
                String str2 = (String) c09u.next();
                if (str2 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0Q(0, str2, strA0k);
                if (str2.endsWith(strA0k)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public static final String A02(Context context, String str) {
        String[] strArr = context.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            return null;
        }
        C03L c03l = new C03L(AbstractC10760Rg.A0k("split_", str, "\\.config\\.(armeabi_v7a|arm64_v8a|x86|x86_64)\\.apk$"));
        C09U c09u = new C09U(strArr);
        while (c09u.hasNext()) {
            String str2 = (String) c09u.next();
            if (str2 == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            if (c03l.A07(str2)) {
                return str2;
            }
        }
        return null;
    }
}
