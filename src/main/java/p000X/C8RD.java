package p000X;

import java.lang.reflect.Method;

/* renamed from: X.8RD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8RD {
    public static Method A00;

    static {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (cls == null) {
                C24750yX.A0F(cls);
            }
            A00 = cls.getMethod("getBoolean", String.class, Boolean.TYPE);
        } catch (ClassNotFoundException e) {
            e = e;
            str = "SystemProperties not found";
            C18960nH.A0H("DefaultRtcLibraryResolver", str, e);
        } catch (NoSuchMethodException e2) {
            e = e2;
            str = "Method not found";
            C18960nH.A0H("DefaultRtcLibraryResolver", str, e);
        }
    }
}
