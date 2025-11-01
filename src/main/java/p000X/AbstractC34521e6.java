package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC34521e6 {
    public static final String A00(Class cls) {
        C24750yX.A0G(cls, 0);
        String name = cls.getName();
        StringBuilder sb = new StringBuilder(name.length() + 11);
        sb.append("<cls>");
        sb.append(name);
        sb.append("</cls>");
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    @NeverInline
    public static String A01(Object obj) {
        return A00(obj.getClass());
    }
}
