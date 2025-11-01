package p000X;

import android.os.Trace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0H0, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0H0 {
    public static final Field A00;
    public static final Method A01;

    static {
        Method declaredMethod;
        Field field = null;
        try {
            declaredMethod = Trace.class.getDeclaredMethod("nativeGetEnabledTags", null);
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            declaredMethod = null;
        }
        A01 = declaredMethod;
        try {
            Field declaredField = Trace.class.getDeclaredField("sEnabledTags");
            declaredField.setAccessible(true);
            field = declaredField;
        } catch (NoSuchFieldException unused2) {
        }
        A00 = field;
    }
}
