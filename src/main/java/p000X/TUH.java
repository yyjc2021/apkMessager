package p000X;

import android.os.DVFSHelper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class TUH {
    public static C1MC A00;
    public static C1MD A01;
    public static C1MD A02;

    static {
        C1MC c1mc = new C1MC("android.os.DVFSHelper");
        A00 = c1mc;
        Class cls = Boolean.TYPE;
        A01 = c1mc.A02("onScrollEvent", cls);
        A02 = A00.A03("onSmoothScrollEvent", cls);
    }

    public static void A00(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (A00.A03) {
            DVFSHelper.onScrollEvent(z);
            return;
        }
        C1MD c1md = A01;
        Object[] objArr = {Boolean.valueOf(z)};
        Method method = c1md.A00;
        if (method != null) {
            try {
                method.invoke(null, objArr);
            } catch (Exception unused) {
            }
        }
    }

    public static void A01(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (A00.A03) {
            DVFSHelper.onSmoothScrollEvent(z);
            return;
        }
        C1MD c1md = A02;
        Object[] objArr = {Boolean.valueOf(z)};
        Method method = c1md.A00;
        if (method != null) {
            try {
                method.invoke(null, objArr);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A02() {
        return A02.A00 != null;
    }

    public static boolean A03() {
        return A00.A05(null);
    }
}
