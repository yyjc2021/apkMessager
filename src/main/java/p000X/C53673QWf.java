package p000X;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.QWf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53673QWf {
    public Object A00;
    public Object A01;
    public boolean A02;

    public static final C53673QWf A00() throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C53673QWf c53673QWf = new C53673QWf();
        c53673QWf.A00 = null;
        c53673QWf.A01 = null;
        c53673QWf.A02 = false;
        Object objA09 = AbstractC272018e.A09(null, 66026);
        try {
            Class<?> cls = Class.forName("android.telephony.MultiSimTelephonyManager");
            for (Constructor<?> constructor : cls.getConstructors()) {
                if (constructor.getParameterTypes().length == 2) {
                    Object objNewInstance = constructor.newInstance(objA09, 0);
                    Object objNewInstance2 = constructor.newInstance(objA09, 1);
                    Method declaredMethod = cls.getDeclaredMethod("getSubscriberInfo", null);
                    declaredMethod.setAccessible(true);
                    c53673QWf.A00 = declaredMethod.invoke(objNewInstance, null);
                    c53673QWf.A01 = declaredMethod.invoke(objNewInstance2, null);
                    z = true;
                    break;
                }
            }
        } catch (ClassNotFoundException | Exception unused) {
        }
        z = false;
        c53673QWf.A02 = z;
        return c53673QWf;
    }

    public static String A01(C53673QWf c53673QWf, String str, int i) {
        String string = null;
        try {
            Object obj = i != 0 ? i != 1 ? null : c53673QWf.A01 : c53673QWf.A00;
            if (obj == null) {
                return null;
            }
            string = obj.getClass().getDeclaredMethod(str, null).invoke(obj, null).toString();
            return string;
        } catch (Exception unused) {
            return string;
        }
    }
}
