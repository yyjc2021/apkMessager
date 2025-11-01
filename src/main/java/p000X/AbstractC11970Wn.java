package p000X;

import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11970Wn {
    public static final C0SJ A00 = new C0SJ(0);

    public static Class A00(String str, ClassLoader classLoader) throws ClassNotFoundException {
        try {
            C0SJ c0sj = A00;
            C0SJ c0sj2 = (C0SJ) c0sj.get(classLoader);
            if (c0sj2 == null) {
                c0sj2 = new C0SJ(0);
                c0sj.put(classLoader, c0sj2);
            }
            Class cls = (Class) c0sj2.get(str);
            if (cls != null) {
                return cls;
            }
            Class<?> cls2 = Class.forName(str, false, classLoader);
            c0sj2.put(str, cls2);
            return cls2;
        } catch (ClassCastException e) {
            throw AbstractC10760Rg.A00(str, ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw AbstractC10760Rg.A00(str, ": make sure class name exists", e2);
        }
    }

    public static boolean A01(ClassLoader classLoader, String str) throws ClassNotFoundException {
        try {
            C0SJ c0sj = A00;
            C0SJ c0sj2 = (C0SJ) c0sj.get(classLoader);
            if (c0sj2 == null) {
                c0sj2 = new C0SJ(0);
                c0sj.put(classLoader, c0sj2);
            }
            Class<?> cls = (Class) c0sj2.get(str);
            if (cls == null) {
                cls = Class.forName(str, false, classLoader);
                c0sj2.put(str, cls);
            }
            return Fragment.class.isAssignableFrom(cls);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public Fragment A02(ClassLoader classLoader, String str) {
        try {
            return (Fragment) A00(str, classLoader).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw AbstractC10760Rg.A00(str, ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw AbstractC10760Rg.A00(str, ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw AbstractC10760Rg.A00(str, ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw AbstractC10760Rg.A00(str, ": calling Fragment constructor caused an exception", e4);
        }
    }
}
