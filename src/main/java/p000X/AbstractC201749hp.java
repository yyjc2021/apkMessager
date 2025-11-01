package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import java.lang.reflect.Method;

/* renamed from: X.9hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201749hp {
    public static final boolean A00() throws ClassNotFoundException {
        try {
            Class<?> cls = AndroidComposeView.A1O;
            if (cls == null) {
                cls = Class.forName("android.os.SystemProperties");
                AndroidComposeView.A1O = cls;
            }
            Method declaredMethod = AndroidComposeView.A1S;
            if (declaredMethod == null) {
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                AndroidComposeView.A1S = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", false) : null;
            return C18O.A1Y(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, true);
        } catch (Exception unused) {
            return false;
        }
    }
}
