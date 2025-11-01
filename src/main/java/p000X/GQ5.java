package p000X;

import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public final class GQ5 {
    public static final GQ5 A00 = new GQ5();
    public static final C0K4 A01;
    public static final C0K4 A02;
    public static final C0K4 A03;
    public static final C0K4 A04;

    static {
        Integer num = C0RG.A0C;
        A03 = AnonymousClass016.A00(num, C36222HJy.A00);
        A01 = AnonymousClass016.A00(num, C36219HJv.A00);
        A02 = AnonymousClass016.A00(num, C36221HJx.A00);
        A04 = AnonymousClass016.A00(num, C36220HJw.A00);
    }

    public static final Method A00(Class cls, String str) throws NoSuchMethodException, SecurityException {
        Method method = null;
        try {
            Class cls2 = (Class) A03.getValue();
            if (cls2 == null) {
                return null;
            }
            method = cls2.getMethod(str, String.class, cls);
            return method;
        } catch (NoSuchMethodException e) {
            AbstractC95744e2.A01.A02("SystemPropertiesService", "Unable to access System Properties method", e);
            return method;
        }
    }

    public final int A01(String str, int i) {
        Integer num;
        try {
            Method method = (Method) A02.getValue();
            Object objInvoke = method != null ? method.invoke(null, str, Integer.valueOf(i)) : null;
            if (!(objInvoke instanceof Integer) || (num = (Integer) objInvoke) == null) {
                return i;
            }
            i = num.intValue();
            return i;
        } catch (Exception e) {
            AbstractC95744e2.A01.A02("SystemPropertiesService", AbstractC10760Rg.A0Z("Exception getting prop ", str), e);
            return i;
        }
    }
}
