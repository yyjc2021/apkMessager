package p000X;

import android.content.res.Resources;
import java.lang.reflect.Method;

/* renamed from: X.3Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69373Fm {
    public static Method A00;
    public static boolean A01;

    public static final void A00(Resources resources) {
        if (!A01) {
            try {
                Method declaredMethod = Class.forName("androidx.appcompat.app.ResourcesFlusher").getDeclaredMethod("flushNougats", Resources.class);
                declaredMethod.setAccessible(true);
                A00 = declaredMethod;
            } catch (Throwable unused) {
            }
            A01 = true;
        }
        Method method = A00;
        if (method != null) {
            try {
                method.invoke(null, resources);
            } catch (Throwable unused2) {
            }
        }
    }
}
