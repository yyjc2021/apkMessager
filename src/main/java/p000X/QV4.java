package p000X;

import java.lang.reflect.Field;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QV4 {
    public static Object A00;
    public static final HashMap A01 = AnonymousClass001.A0w();

    public static final Object A00(Object obj, String str) throws SecurityException {
        Class<?> superclass = obj.getClass();
        C24750yX.A0G(superclass, 2);
        C52848PuS c52848PuS = new C52848PuS();
        c52848PuS.A01 = str;
        c52848PuS.A00 = superclass;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashMap map = A01;
        Field field = (Field) map.get(c52848PuS);
        if (field == null) {
            do {
                Field[] declaredFields = superclass.getDeclaredFields();
                C24750yX.A0C(declaredFields);
                int length = declaredFields.length;
                for (int i = 0; i < length; i++) {
                    field = declaredFields[i];
                    if (C24750yX.areEqual(field.getName(), str)) {
                        field.setAccessible(true);
                        map.put(c52848PuS, field);
                    }
                }
                superclass = superclass.getSuperclass();
            } while (superclass != null);
            return null;
        }
        return field.get(obj);
    }
}
