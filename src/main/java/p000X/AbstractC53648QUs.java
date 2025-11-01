package p000X;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.QUs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53648QUs {
    public static final AbstractC53648QUs A00;

    static {
        AbstractC53648QUs pre;
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    pre = new PRG(declaredField.get(null), cls.getMethod("allocateInstance", Class.class));
                } catch (Exception unused) {
                    pre = new PRE();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod2.setAccessible(true);
                pre = new PRH(iIntValue, declaredMethod2);
            }
        } catch (Exception unused3) {
            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            declaredMethod3.setAccessible(true);
            pre = new PRF(declaredMethod3);
        }
        A00 = pre;
    }

    public static void A00(Class cls) {
        String strA00 = QPd.A00(cls);
        if (strA00 != null) {
            throw AnonymousClass001.A0J(AbstractC10760Rg.A0Z("UnsafeAllocator is used for non-instantiable type: ", strA00));
        }
    }
}
