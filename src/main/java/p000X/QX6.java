package p000X;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QX6 {
    public Class A00;
    public boolean A01;
    public final List A03 = AnonymousClass001.A0t();
    public final Map A04 = AnonymousClass001.A0w();
    public final Map A05 = AnonymousClass001.A0w();
    public final StringBuilder A02 = AnonymousClass001.A0l(128);

    public static boolean A00(Class cls, Method method, QX6 qx6) {
        StringBuilder sb = qx6.A02;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        String strA0e = AnonymousClass001.A0e(cls.getName(), sb);
        Class<?> declaringClass = method.getDeclaringClass();
        Map map = qx6.A05;
        Class cls2 = (Class) map.put(strA0e, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        map.put(strA0e, cls2);
        return false;
    }
}
