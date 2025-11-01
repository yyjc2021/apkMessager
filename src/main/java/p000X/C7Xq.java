package p000X;

import java.lang.reflect.Constructor;

/* renamed from: X.7Xq, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Xq {
    public static C7Xq A01;
    public Constructor A00;

    public C7Xq() {
        try {
            Constructor<?> constructor = Class.forName("android.app.RemoteServiceException").getConstructor(String.class);
            this.A00 = constructor;
            constructor.setAccessible(true);
        } catch (Throwable unused) {
            this.A00 = null;
        }
    }
}
