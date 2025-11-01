package p000X;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.Qle, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54006Qle {
    public static final PlL A00;

    static {
        PlL prm;
        try {
            prm = new PRN();
        } catch (NoSuchMethodException unused) {
            prm = new PRM();
        }
        A00 = prm;
    }

    public static String A00(AccessibleObject accessibleObject) {
        StringBuilder sbA0k;
        String strA01;
        String string = "'";
        if (accessibleObject instanceof Field) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("field '");
            Field field = (Field) accessibleObject;
            strA01 = AbstractC10760Rg.A0k(field.getDeclaringClass().getName(), "#", field.getName());
        } else if (accessibleObject instanceof Method) {
            Executable executable = (Executable) accessibleObject;
            StringBuilder sbA0o = AnonymousClass001.A0o(executable.getName());
            A02(sbA0o, executable);
            strA01 = sbA0o.toString();
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("method '");
            sbA0k.append(executable.getDeclaringClass().getName());
            sbA0k.append("#");
        } else {
            boolean z = accessibleObject instanceof Constructor;
            sbA0k = AnonymousClass001.A0k();
            if (!z) {
                sbA0k.append("<unknown AccessibleObject> ");
                string = accessibleObject.toString();
                return AnonymousClass001.A0e(string, sbA0k);
            }
            sbA0k.append("constructor '");
            strA01 = A01((Constructor) accessibleObject);
        }
        sbA0k.append(strA01);
        return AnonymousClass001.A0e(string, sbA0k);
    }

    public static String A01(Constructor constructor) {
        StringBuilder sbA0o = AnonymousClass001.A0o(constructor.getDeclaringClass().getName());
        A02(sbA0o, constructor);
        return sbA0o.toString();
    }

    public static void A02(StringBuilder sb, AccessibleObject accessibleObject) {
        sb.append('(');
        Class<?>[] parameterTypes = ((Executable) accessibleObject).getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                AnonymousClass001.A1G(sb);
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }

    public static void A03(AccessibleObject accessibleObject) throws SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            throw new C51981PQq(AbstractC10760Rg.A0k("Failed making ", A00(accessibleObject), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type."), e);
        }
    }
}
