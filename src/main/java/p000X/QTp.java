package p000X;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.NamedCompanion;

/* loaded from: classes10.dex */
public abstract class QTp {
    public static final C47R A00(Object obj, C47R... c47rArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        try {
            int length = c47rArr.length;
            int i = 0;
            if (length == 0) {
                clsArr = new Class[0];
            } else {
                clsArr = new Class[length];
                do {
                    clsArr[i] = C47R.class;
                    i++;
                } while (i < length);
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(c47rArr, length));
            if (objInvoke instanceof C47R) {
                return (C47R) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
        return null;
    }

    public static final C47R A01(InterfaceC09800Mt interfaceC09800Mt, C47R... c47rArr) {
        Serializable serializable;
        Field field;
        Object obj;
        C47R c47rA00;
        C47R c47r;
        C47R c47rA002;
        C24750yX.A0G(c47rArr, 1);
        Class clsA00 = AbstractC069308o.A00(interfaceC09800Mt);
        C47R[] c47rArr2 = (C47R[]) Arrays.copyOf(c47rArr, c47rArr.length);
        C24750yX.A0G(c47rArr2, 1);
        if (clsA00.isEnum() && clsA00.getAnnotation(Serializable.class) == null && clsA00.getAnnotation(Polymorphic.class) == null) {
            Object[] enumConstants = clsA00.getEnumConstants();
            String canonicalName = clsA00.getCanonicalName();
            C24750yX.A0C(canonicalName);
            C24750yX.A0K(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
            return new C2WW(canonicalName, (Enum[]) enumConstants);
        }
        int length = c47rArr2.length;
        C47R[] c47rArr3 = (C47R[]) Arrays.copyOf(c47rArr2, length);
        Object obj2 = null;
        try {
            Field declaredField = clsA00.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj2 = declaredField.get(null);
        } catch (Throwable unused) {
        }
        if (obj2 != null && (c47rA002 = A00(obj2, (C47R[]) Arrays.copyOf(c47rArr3, c47rArr3.length))) != null) {
            return c47rA002;
        }
        String canonicalName2 = clsA00.getCanonicalName();
        if (canonicalName2 != null) {
            int i = 0;
            if (!C24750yX.A0W("java.", 1, canonicalName2) && !C24750yX.A0W("kotlin.", 1, canonicalName2)) {
                Field[] declaredFields = clsA00.getDeclaredFields();
                C24750yX.A0C(declaredFields);
                int length2 = declaredFields.length;
                Field field2 = null;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 < length2) {
                        Field field3 = declaredFields[i2];
                        if (C24750yX.areEqual(field3.getName(), "INSTANCE") && C24750yX.areEqual(field3.getType(), clsA00) && Modifier.isStatic(field3.getModifiers())) {
                            if (z) {
                                break;
                            }
                            field2 = field3;
                            z = true;
                        }
                        i2++;
                    } else if (z && field2 != null) {
                        Object obj3 = field2.get(null);
                        Method[] methods = clsA00.getMethods();
                        C24750yX.A0C(methods);
                        int length3 = methods.length;
                        Method method = null;
                        boolean z2 = false;
                        while (true) {
                            if (i < length3) {
                                Method method2 = methods[i];
                                if (C24750yX.areEqual(method2.getName(), "serializer")) {
                                    Class<?>[] parameterTypes = method2.getParameterTypes();
                                    C24750yX.A0C(parameterTypes);
                                    if (parameterTypes.length == 0 && C24750yX.areEqual(method2.getReturnType(), C47R.class)) {
                                        if (z2) {
                                            break;
                                        }
                                        method = method2;
                                        z2 = true;
                                    }
                                }
                                i++;
                            } else if (z2 && method != null) {
                                Object objInvoke = method.invoke(obj3, null);
                                if ((objInvoke instanceof C47R) && (c47r = (C47R) objInvoke) != null) {
                                    return c47r;
                                }
                            }
                        }
                    }
                }
            }
        }
        C47R[] c47rArr4 = (C47R[]) Arrays.copyOf(c47rArr2, length);
        Class<?>[] declaredClasses = clsA00.getDeclaredClasses();
        C24750yX.A0C(declaredClasses);
        int length4 = declaredClasses.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length4) {
                break;
            }
            Class<?> cls = declaredClasses[i3];
            if (cls.getAnnotation(NamedCompanion.class) != null) {
                String simpleName = cls.getSimpleName();
                C24750yX.A0C(simpleName);
                Object obj4 = null;
                try {
                    Field declaredField2 = clsA00.getDeclaredField(simpleName);
                    declaredField2.setAccessible(true);
                    obj4 = declaredField2.get(null);
                } catch (Throwable unused2) {
                }
                if (obj4 != null && (c47rA00 = A00(obj4, (C47R[]) Arrays.copyOf(c47rArr4, c47rArr4.length))) != null) {
                    return c47rA00;
                }
            } else {
                i3++;
            }
        }
        C47R c47r2 = null;
        try {
            Class<?>[] declaredClasses2 = clsA00.getDeclaredClasses();
            C24750yX.A0C(declaredClasses2);
            int length5 = declaredClasses2.length;
            int i4 = 0;
            Class<?> cls2 = null;
            boolean z3 = false;
            while (true) {
                if (i4 < length5) {
                    Class<?> cls3 = declaredClasses2[i4];
                    if (C24750yX.areEqual(cls3.getSimpleName(), "$serializer")) {
                        if (z3) {
                            break;
                        }
                        z3 = true;
                        cls2 = cls3;
                    }
                    i4++;
                } else {
                    if (!z3 || cls2 == null || (field = cls2.getField("INSTANCE")) == null) {
                        break;
                    }
                    obj = field.get(null);
                }
            }
            obj = null;
        } catch (NoSuchFieldException unused3) {
        }
        if (obj instanceof C47R) {
            c47r2 = (C47R) obj;
            if (c47r2 != null) {
                return c47r2;
            }
        }
        if (clsA00.getAnnotation(Polymorphic.class) != null || ((serializable = (Serializable) clsA00.getAnnotation(Serializable.class)) != null && AbstractC93744aC.A1U(PolymorphicSerializer.class, AbstractC93734aB.A1G(serializable.with())))) {
            return new PolymorphicSerializer(AbstractC93734aB.A1G(clsA00));
        }
        return null;
    }
}
