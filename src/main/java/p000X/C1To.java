package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: X.1To, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1To {
    public static final Activity A00() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        Field declaredField = null;
        Field declaredField2 = null;
        ActivityThread activityThreadA00 = AbstractC17070ja.A00();
        if (activityThreadA00 != null) {
            try {
                Field declaredField3 = ActivityThread.class.getDeclaredField("mActivities");
                declaredField3.setAccessible(true);
                obj = declaredField3.get(activityThreadA00);
            } catch (Error | Exception unused) {
            }
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
            } else {
                Map map = (Map) obj;
                if (!map.isEmpty()) {
                    boolean z = false;
                    for (Object obj2 : map.values()) {
                        if (!z) {
                            z = true;
                            C24750yX.A0G(obj2, 1);
                            Class<?> cls = obj2.getClass();
                            declaredField2 = cls.getDeclaredField("paused");
                            C24750yX.A0C(declaredField2);
                            declaredField2.setAccessible(true);
                            declaredField = cls.getDeclaredField("activity");
                            declaredField.setAccessible(true);
                        }
                        if (!declaredField2.getBoolean(obj2)) {
                            Object obj3 = declaredField.get(obj2);
                            if (obj3 != null) {
                                return (Activity) obj3;
                            }
                            C24750yX.A0K(obj3, "null cannot be cast to non-null type android.app.Activity");
                        }
                    }
                    return null;
                }
            }
            throw C0RU.createAndThrow();
        }
        return null;
    }
}
