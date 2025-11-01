package p000X;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0E4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0E4 extends C058002x {
    public static C0E4 A05;
    public final Method A00;
    public final Method A01;
    public final Method A02;
    public final Method A03;
    public final Method A04;

    @Override // p000X.C058002x
    public Class A01(String str) {
        Method method = this.A00;
        if (method == null) {
            return null;
        }
        try {
            return (Class) method.invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p000X.C058002x
    public Constructor A02(Class cls, Class... clsArr) {
        Method method = this.A01;
        if (method == null) {
            return null;
        }
        try {
            return (Constructor) method.invoke(cls, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p000X.C058002x
    public Field A03(Class cls, String str) {
        Method method = this.A02;
        if (method == null) {
            return null;
        }
        try {
            Field field = (Field) method.invoke(cls, str);
            if (field != null) {
                field.setAccessible(true);
            }
            return field;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p000X.C058002x
    public Method A04(Class cls, String str, Class... clsArr) {
        Method method = this.A04;
        if (method == null) {
            return null;
        }
        try {
            return (Method) method.invoke(cls, str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p000X.C058002x
    public Field[] A05(Class cls) {
        Method method = this.A03;
        if (method == null) {
            return null;
        }
        try {
            return (Field[]) method.invoke(cls, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public C0E4() {
        Method declaredMethod;
        Method declaredMethod2;
        Method declaredMethod3;
        Method declaredMethod4;
        Method declaredMethod5 = null;
        try {
            declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable unused) {
            declaredMethod = null;
            declaredMethod2 = null;
        }
        try {
            declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
        } catch (Throwable unused2) {
            declaredMethod2 = null;
            declaredMethod3 = null;
            declaredMethod4 = null;
            this.A00 = declaredMethod;
            this.A04 = declaredMethod2;
            this.A02 = declaredMethod3;
            this.A03 = declaredMethod4;
            this.A01 = declaredMethod5;
        }
        try {
            declaredMethod3 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            try {
                declaredMethod4 = Class.class.getDeclaredMethod("getDeclaredFields", null);
                try {
                    declaredMethod5 = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                declaredMethod4 = null;
            }
        } catch (Throwable unused5) {
            declaredMethod3 = null;
            declaredMethod4 = null;
            this.A00 = declaredMethod;
            this.A04 = declaredMethod2;
            this.A02 = declaredMethod3;
            this.A03 = declaredMethod4;
            this.A01 = declaredMethod5;
        }
        this.A00 = declaredMethod;
        this.A04 = declaredMethod2;
        this.A02 = declaredMethod3;
        this.A03 = declaredMethod4;
        this.A01 = declaredMethod5;
    }
}
