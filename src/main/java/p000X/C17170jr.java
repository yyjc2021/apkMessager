package p000X;

import android.content.Context;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C17170jr {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public C17170jr(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }

    public void A01(Context context, C058002x c058002x) {
        A00(context, c058002x, this, true);
    }

    public static void A00(Context context, C058002x c058002x, C17170jr c17170jr, boolean z) throws IllegalAccessException, IllegalArgumentException {
        Field fieldA03;
        Object obj;
        String str;
        Class clsA01;
        try {
            String str2 = c17170jr.A02;
            Object systemService = context.getSystemService(str2);
            if (systemService != null) {
                String str3 = c17170jr.A03;
                if (str3 != null) {
                    Method methodA04 = c058002x.A04(systemService.getClass(), str3, new Class[0]);
                    if (methodA04 == null) {
                        return;
                    }
                    methodA04.setAccessible(true);
                    try {
                        methodA04.invoke(null, new Object[0]);
                    } catch (Exception unused) {
                    }
                }
                String str4 = c17170jr.A00;
                if (str4 == null || (fieldA03 = c058002x.A03(systemService.getClass(), str4)) == null || (obj = fieldA03.get(systemService)) == null || (str = c17170jr.A01) == null || (clsA01 = c058002x.A01(str)) == null) {
                    return;
                }
                fieldA03.set(systemService, new C03F(clsA01, obj, str2, z).A00);
            }
        } catch (Throwable unused2) {
        }
    }

    public C17170jr(String str, String str2, String str3, String str4) {
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
        this.A03 = str4;
    }
}
