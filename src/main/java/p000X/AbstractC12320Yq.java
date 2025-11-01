package p000X;

import android.os.Build;
import android.os.Trace;
import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12320Yq {
    public static long A00;
    public static Method A01;
    public static Method A02;
    public static Method A03;

    @NeverInline
    public static void A00(Exception exc) throws Throwable {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw AnonymousClass001.A0U(cause);
            }
            throw cause;
        }
    }

    public static void A02(String str, int i) throws Throwable {
        int i2 = Build.VERSION.SDK_INT;
        if (str.length() > 127) {
            str = AnonymousClass001.A0d(str, StringTreeSet.OFFSET_BASE_ENCODING);
        }
        if (i2 >= 29) {
            AbstractC12340Ys.A00(str, i);
            return;
        }
        try {
            Method method = A01;
            if (method == null) {
                method = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                A01 = method;
            }
            method.invoke(null, Long.valueOf(A00), str, Integer.valueOf(i));
        } catch (Exception e) {
            A00(e);
        }
    }

    public static void A03(String str, int i) throws Throwable {
        int i2 = Build.VERSION.SDK_INT;
        if (str.length() > 127) {
            str = AnonymousClass001.A0d(str, StringTreeSet.OFFSET_BASE_ENCODING);
        }
        if (i2 >= 29) {
            AbstractC12340Ys.A01(str, i);
            return;
        }
        try {
            Method method = A02;
            if (method == null) {
                method = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                A02 = method;
            }
            method.invoke(null, Long.valueOf(A00), str, Integer.valueOf(i));
        } catch (Exception e) {
            A00(e);
        }
    }

    public static boolean A04() throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC12340Ys.A02();
        }
        try {
            Method method = A03;
            if (method == null) {
                A00 = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                A03 = method;
            }
            return ((Boolean) method.invoke(null, Long.valueOf(A00))).booleanValue();
        } catch (Exception e) {
            A00(e);
            return false;
        }
    }

    public static void A01(String str) {
        if (str.length() > 127) {
            str = AnonymousClass001.A0d(str, StringTreeSet.OFFSET_BASE_ENCODING);
        }
        C0T6.A01(str, -1442799994);
    }
}
