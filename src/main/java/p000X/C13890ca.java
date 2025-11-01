package p000X;

import android.os.Build;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13890ca extends AbstractC13880cZ {
    public static final boolean A00;

    static {
        A00 = Build.VERSION.SDK_INT >= 31;
    }

    public static void A00(ClassLoader classLoader, String str, JSONObject jSONObject) throws JSONException, SecurityException {
        for (Field field : classLoader.loadClass(str).getDeclaredFields()) {
            String name = field.getName();
            if (name.endsWith("_TIMEOUT") || name.endsWith("_TIMEOUT_MS")) {
                field.setAccessible(true);
                if (field.getType() == Integer.TYPE) {
                    jSONObject.put(name, field.getInt(null));
                } else if (field.getType() == Long.TYPE) {
                    jSONObject.put(name, field.getLong(null));
                }
            }
        }
    }

    public String A01() {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (!A00) {
            try {
                ClassLoader classLoader = this.A01;
                if (classLoader != null) {
                    A00(classLoader, "com.android.server.am.ActivityManagerService", jSONObjectA15);
                    A00(classLoader, "com.android.server.am.ActiveServices", jSONObjectA15);
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 29) {
                        A00(classLoader, "com.android.server.wm.ActivityTaskManagerService", jSONObjectA15);
                    }
                    if (i >= 30 && C03E.A00) {
                        jSONObjectA15.put("KEY_DISPATCHING_TIMEOUT_MS", AnonymousClass001.A0s(Class.forName("android.os.InputConstants"), "DEFAULT_DISPATCHING_TIMEOUT_MILLIS").getInt(null));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA15.toString();
    }
}
