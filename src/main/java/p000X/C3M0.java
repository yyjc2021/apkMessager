package p000X;

/* renamed from: X.3M0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3M0 {
    public static final boolean A00 = AnonymousClass001.A1S(System.getProperty("org.graalvm.nativeimage.imagecode"));

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Class cls) {
        boolean z;
        if (A00) {
            z = "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"));
        }
        if (!z) {
            return false;
        }
        if (cls.getDeclaredFields().length != 0) {
            C39001mO[] c39001mOArr = C38991mN.A01;
            Class superclass = cls.getSuperclass();
            if (superclass == null || !"java.lang.Record".equals(superclass.getName())) {
                return false;
            }
        }
        return cls.getDeclaredMethods().length == 0 && cls.getDeclaredConstructors().length == 0;
    }
}
