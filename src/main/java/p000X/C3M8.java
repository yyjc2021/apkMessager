package p000X;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.3M8 */
/* loaded from: classes2.dex */
public final class C3M8 {
    public static final C3M8 A03;
    public static final RuntimeException A04;
    public final Method A00;
    public final Method A01;
    public final Method A02;

    static {
        C3M8 c3m8 = null;
        try {
            e = null;
            c3m8 = new C3M8();
        } catch (RuntimeException e) {
            e = e;
        }
        A03 = c3m8;
        A04 = e;
    }

    public C3M8() throws ClassNotFoundException {
        try {
            this.A02 = Class.class.getMethod(AbstractC50862Ofx.A00(237), null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.A00 = cls.getMethod("getName", null);
            this.A01 = cls.getMethod("getType", null);
        } catch (Exception e) {
            throw C18N.A0r(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", AnonymousClass001.A0Y(e), e.getMessage()), e);
        }
    }

    public static Object[] A00(C3M8 c3m8, Class cls) {
        boolean zEquals;
        try {
            return (Object[]) c3m8.A02.invoke(cls, null);
        } catch (Exception e) {
            e = e;
            if (C3M0.A00 && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"))) {
                if (e instanceof InvocationTargetException) {
                    e = e.getCause();
                }
                zEquals = AnonymousClass001.A0Y(e).equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
            } else {
                zEquals = false;
            }
            if (zEquals) {
                return null;
            }
            throw AbstractC10760Rg.A04("Failed to access RecordComponents of type ", C38991mN.A06(cls));
        }
    }
}
