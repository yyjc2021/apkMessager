package p000X;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.concurrent.FutureTask;

/* renamed from: X.0Fa */
/* loaded from: classes.dex */
public final class C08390Fa {
    public static final Object A00 = new Object();
    public static final HashMap A01 = new HashMap();

    public static final Object A00(Class cls, Object obj, String str, int i) {
        Field field;
        Field fieldA0s;
        Field field2;
        try {
            synchronized (C08390Fa.class) {
                HashMap map = A01;
                Object[] objArr = (Object[]) map.get(cls);
                if (objArr == null) {
                    objArr = new Object[6];
                    map.put(cls, objArr);
                }
                Object obj2 = objArr[i];
                field = null;
                if (obj2 != null) {
                    if (obj2 == A00) {
                        obj2 = null;
                    }
                    field2 = (Field) obj2;
                } else {
                    try {
                        fieldA0s = AnonymousClass001.A0s(cls, str);
                        field2 = fieldA0s;
                    } catch (NoSuchFieldException unused) {
                        fieldA0s = null;
                        field2 = null;
                    }
                    if (fieldA0s == null) {
                        objArr[i] = A00;
                    } else {
                        objArr[i] = fieldA0s;
                    }
                }
                field = field2;
            }
            if (field != null) {
                return field.get(obj);
            }
            return null;
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }

    public static final String A01(Object obj) {
        Object objA00;
        C24750yX.A0G(obj, 0);
        Object obj2 = null;
        int i = 100;
        while (true) {
            int i2 = i - 1;
            if (i <= 0 || obj == obj2 || (obj instanceof InterfaceC08400Fb)) {
                break;
            }
            if (obj instanceof C0M5) {
                objA00 = ((C0M5) obj).getInnerRunnable();
            } else if (obj instanceof FutureTask) {
                objA00 = obj;
            } else {
                try {
                    String name = obj.getClass().getName();
                    C24750yX.A0C(name);
                    if (!name.startsWith("com.google.common.util.concurrent.Futures$")) {
                        break;
                    }
                    Class<?> cls = obj.getClass();
                    objA00 = A00(cls, obj, "function", 1);
                    if (objA00 == null && (objA00 = A00(cls, obj, "val$function", 2)) == null && (objA00 = A00(cls, obj, "val$callback", 3)) == null) {
                        objA00 = null;
                    }
                    if (objA00 == null) {
                        break;
                    }
                } catch (IncompatibleClassChangeError unused) {
                }
            }
            obj2 = obj;
            obj = objA00;
            i = i2;
        }
        if (obj instanceof InterfaceC08400Fb) {
            return ((InterfaceC08400Fb) obj).getRunnableName();
        }
        String strA00 = C03T.A00(obj.getClass());
        C24750yX.A0C(strA00);
        return strA00;
    }
}
