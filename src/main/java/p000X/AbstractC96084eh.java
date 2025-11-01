package p000X;

import java.lang.reflect.Modifier;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC96084eh {
    public static int A00;
    public static final C09990Nr A02 = C09990Nr.A00("ArtDistract");
    public static final C0Ns A01 = new C0Ns("ArtDistract");

    public static void A00(String str, Object... objArr) throws ClassNotFoundException {
        String str2;
        String str3 = String.format(str, objArr);
        A02.A09(str3, new Object[0], 5);
        C0Ns c0Ns = A01;
        C09990Nr c09990Nr = C0Ns.A06;
        AnonymousClass066.A00(str3);
        String str4 = String.format(str3, new Object[0]);
        synchronized (c0Ns.A01) {
            str2 = (String) c0Ns.A03.put("ArtDistractVerifyErr", str4);
        }
        c0Ns.A00 = null;
        if (str2 != null) {
            c09990Nr.A08("Error Message for category %s was overwritten.\n\t old: %s \n\t new: %s", "ArtDistractVerifyErr", str2, str3);
        }
        c09990Nr.A09(str4, new Object[0], 5);
        C0Ns.A00(c0Ns);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0128, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2 A[PHI: r10
      0x00e2: PHI (r10v7 int) = (r10v3 int), (r10v3 int), (r10v8 int) binds: [B:30:0x00dd, B:32:0x00e0, B:28:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C96234f3 c96234f3, C96234f3 c96234f32) throws ClassNotFoundException {
        int length;
        int length2;
        int length3;
        int length4;
        Class<?> cls;
        C96234f3 c96234f33;
        C96234f3 c96234f34;
        Object[] objArr;
        String str;
        if (A02(c96234f3.A00.getReturnType(), c96234f32.A00.getReturnType(), "Method %s cannot be used as method %s because it's return type is too different.", c96234f3, c96234f32)) {
            Class<?>[] parameterTypes = c96234f3.A00.getParameterTypes();
            Class<?>[] parameterTypes2 = c96234f32.A00.getParameterTypes();
            boolean zIsStatic = Modifier.isStatic(c96234f3.A00.getModifiers());
            boolean zIsStatic2 = Modifier.isStatic(c96234f32.A00.getModifiers());
            if (zIsStatic == zIsStatic2) {
                length = parameterTypes.length;
                length4 = parameterTypes2.length;
                if (length != length4) {
                    objArr = new Object[]{c96234f3, Integer.valueOf(length), c96234f32, Integer.valueOf(length4), zIsStatic ? "static" : "non-static", zIsStatic ? "" : " (including implicit 'this' param)"};
                    str = "Method %s [args: %d] cannot be used for method %s [args: %d] because as both %s methods they must have the same number of args%s.";
                } else if (!zIsStatic) {
                    int i = 1;
                    if (zIsStatic2) {
                        i = 0;
                        if (zIsStatic2) {
                            for (int i2 = zIsStatic ? 0 : 1; i < length && i2 < length4; i2++) {
                                Class<?> cls2 = parameterTypes[i];
                                Class<?> cls3 = parameterTypes2[i2];
                                if (!A02(cls2, cls3, "Method %s cannot be used as method %s because arg %s at idx %d must be usable for the other method's arg %s at idx %d.", c96234f3, c96234f32, cls2, Integer.valueOf(i), cls3, Integer.valueOf(i2))) {
                                    break;
                                }
                                i++;
                            }
                            Class<?>[] exceptionTypes = c96234f3.A00.getExceptionTypes();
                            Class<?>[] exceptionTypes2 = c96234f32.A00.getExceptionTypes();
                            int i3 = 0;
                            while (i3 < exceptionTypes.length) {
                                Class<?> cls4 = exceptionTypes[i3];
                                for (int i4 = 0; i4 <= exceptionTypes2.length; i4++) {
                                    if (exceptionTypes2[i3].isAssignableFrom(cls4)) {
                                        break;
                                    }
                                }
                                objArr = new Object[]{c96234f3, c96234f32, cls4.getSimpleName()};
                                str = "Method %s cannot be used as method %s since it has a checked exception (%s) not handled.";
                            }
                            return true;
                        }
                    }
                }
                A00(str, objArr);
            } else {
                if (zIsStatic) {
                    AnonymousClass066.A04(!zIsStatic2);
                    length2 = parameterTypes.length;
                    length = length2;
                    length4 = parameterTypes2.length;
                    length3 = length4 + 1;
                    AnonymousClass066.A04(C18O.A1T(length2));
                    cls = parameterTypes[0];
                    c96234f34 = c96234f3;
                    c96234f33 = c96234f32;
                } else {
                    AnonymousClass066.A04(zIsStatic2);
                    length = parameterTypes.length;
                    length2 = length + 1;
                    length3 = parameterTypes2.length;
                    length4 = length3;
                    AnonymousClass066.A04(C18O.A1T(length3));
                    cls = parameterTypes2[0];
                    c96234f33 = c96234f3;
                    c96234f34 = c96234f32;
                }
                if (length2 != length3) {
                    objArr = new Object[]{c96234f3, Integer.valueOf(length2), c96234f32, Integer.valueOf(length3), c96234f33.A00.getName()};
                    str = "Method %s [args: %d] cannot be used for method %s [args: %d] because %s is not static and hence has an implicit 'this' param, so it must have one less args.";
                    A00(str, objArr);
                } else {
                    if (!A02(cls, c96234f33.A00.getDeclaringClass(), "Method %s cannot be used as method %s because %s's first param %s must be able to be used as a 'this' for the other methods %s class %s.", c96234f3, c96234f32, c96234f34.A00.getName(), cls, c96234f33.A00.getName(), c96234f33.A00.getDeclaringClass().getSimpleName())) {
                        return false;
                    }
                    if (!zIsStatic) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean A02(Class cls, Class cls2, String str, Object... objArr) throws ClassNotFoundException {
        if (cls2.isAssignableFrom(cls)) {
            return true;
        }
        String strA0Z = AbstractC10760Rg.A0Z(str, "Reason: Class %s cannot be cast to class %s");
        int length = objArr.length;
        C17800l2 c17800l2 = new C17800l2();
        AnonymousClass066.A04(length <= length);
        c17800l2.A01 = objArr;
        c17800l2.A00 = length;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(strA0Z, c17800l2, cls.getName(), cls2.getName());
        return false;
    }
}
