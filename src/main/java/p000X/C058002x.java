package p000X;

import android.os.Build;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02x */
/* loaded from: classes.dex */
public class C058002x {
    public static C058002x A00 = new C058002x();
    public static C058002x A01;
    public static final boolean A02;

    static {
        A02 = Build.VERSION.SDK_INT <= 31;
    }

    public static C058002x A00() {
        C058002x c058002x = A01;
        C058002x c058002x2 = c058002x;
        if (c058002x == null) {
            C058002x c058002x3 = A00;
            A01 = c058002x3;
            c058002x2 = c058002x3;
            if (A02) {
                C0E4 c0e4 = C0E4.A05;
                C0E4 c0e42 = c0e4;
                if (c0e4 == null) {
                    C0E4 c0e43 = new C0E4();
                    C0E4.A05 = c0e43;
                    c0e42 = c0e43;
                }
                A01 = c0e42;
                c058002x2 = c0e42;
            }
        }
        return c058002x2;
    }

    public Class A01(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Constructor A02(Class cls, Class... clsArr) {
        try {
            return cls.getConstructor(clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Field A03(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public Method A04(Class cls, String str, Class... clsArr) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public Field[] A05(Class cls) {
        try {
            return cls.getDeclaredFields();
        } catch (Throwable unused) {
            return null;
        }
    }
}
