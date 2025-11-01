package p000X;

import java.lang.reflect.Array;

/* renamed from: X.0ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17610ki {
    public static final Object[] A00 = new Object[0];
    public static final C09990Nr A01 = C09990Nr.A00("ArrayUtil");

    public static Object[] A00(Class cls, int i) {
        if (cls == null || cls == Object[].class) {
            return i > 0 ? new Object[i] : A00;
        }
        Class<?> componentType = cls.getComponentType();
        AnonymousClass066.A00(componentType);
        return (Object[]) Array.newInstance(componentType, i);
    }
}
