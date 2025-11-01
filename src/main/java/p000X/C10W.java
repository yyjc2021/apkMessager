package p000X;

import java.util.HashMap;

/* renamed from: X.10W */
/* loaded from: classes.dex */
public abstract class C10W {
    public static String A00(long j) {
        return AnonymousClass002.A08("%.3f", new Object[]{Double.valueOf(j / 1000.0d)});
    }

    public static HashMap A01(String... strArr) {
        int length = strArr.length;
        if (length % 2 != 0) {
            throw AnonymousClass001.A0L("Map must have an even (or zero) number of parameters");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < length; i += 2) {
            String str = strArr[i];
            if (str == null) {
                str = "";
            }
            String str2 = strArr[i + 1];
            if (str2 == null) {
                str2 = "";
            }
            mapA0w.put(str, str2);
        }
        return mapA0w;
    }
}
