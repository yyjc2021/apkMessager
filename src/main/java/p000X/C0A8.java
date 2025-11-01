package p000X;

import java.lang.reflect.Field;

/* renamed from: X.0A8 */
/* loaded from: classes.dex */
public abstract class C0A8 {
    @Deprecated
    public static boolean A00(C0X0 c0x0) throws NoSuchFieldException, SecurityException {
        if (!(c0x0 instanceof C07K)) {
            return false;
        }
        try {
            Field declaredField = C0X0.class.getDeclaredField("mExecutingActions");
            declaredField.setAccessible(true);
            return ((Boolean) declaredField.get(c0x0)).booleanValue();
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return false;
        }
    }

    public static boolean A01(C0X0 c0x0) {
        return (!(c0x0 instanceof C07K) || c0x0.A1S() || c0x0.A0B) ? false : true;
    }
}
