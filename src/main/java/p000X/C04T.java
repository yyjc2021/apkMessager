package p000X;

import android.content.Context;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.04T */
/* loaded from: classes.dex */
public final class C04T {
    public static C058002x A02;
    public static C04T A03;
    public final Context A00;
    public final Map A01 = new HashMap();

    public static C04T A00(Context context) {
        if (A03 == null) {
            A03 = new C04T(context);
            A02 = C058002x.A00();
        }
        return A03;
    }

    public C04T(Context context) {
        this.A00 = context.getApplicationContext();
    }

    public Object A01(Object obj, String str) {
        Class<?> cls = obj.getClass();
        Map map = this.A01;
        C0FR c0fr = (C0FR) map.get(cls);
        if (c0fr == null) {
            c0fr = new C0FR(this.A00, cls);
            map.put(cls, c0fr);
        }
        Field field = (Field) c0fr.A00.get(str);
        Object obj2 = null;
        if (field == null) {
            return null;
        }
        try {
            obj2 = field.get(obj);
            return obj2;
        } catch (Throwable unused) {
            return obj2;
        }
    }
}
