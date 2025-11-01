package p000X;

import android.content.Context;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0FR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FR {
    public final Map A00 = new HashMap();

    private void A00(Context context, Class cls) {
        C058002x c058002x;
        Field[] fieldArrA05;
        if (cls == null || (c058002x = C04T.A02) == null) {
            return;
        }
        try {
            fieldArrA05 = c058002x.A05(cls);
        } catch (Throwable unused) {
        }
        if (fieldArrA05 != null) {
            for (Field field : fieldArrA05) {
                field.setAccessible(true);
                this.A00.put(field.getName(), field);
            }
            A00(context, cls.getSuperclass());
        }
    }

    public C0FR(Context context, Class cls) {
        A00(context, cls);
    }
}
