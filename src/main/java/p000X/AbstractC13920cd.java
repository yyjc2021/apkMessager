package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC13920cd {
    public static boolean A00;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba A[Catch: all -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:17:0x006e, B:19:0x0072, B:21:0x0085, B:23:0x0089, B:26:0x00a5, B:35:0x00ba), top: B:59:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Context context, String str, boolean z) {
        String string;
        Field field;
        Object objNewInstance;
        SharedPreferences sharedPreferences = context.getSharedPreferences("services_system_config", 0);
        String str2 = Build.FINGERPRINT;
        if (!str2.equals(sharedPreferences.getString("system_fingerprint", null))) {
            sharedPreferences.edit().clear().putString("system_fingerprint", str2).apply();
            string = null;
        } else if (1 != sharedPreferences.getInt("services_system_config_version", -1)) {
            sharedPreferences.edit().clear().putInt("services_system_config_version", 1).apply();
            string = null;
        } else {
            string = sharedPreferences.getString(str, null);
        }
        if (string == null || "{}".equals(string)) {
            if (str.equals("lmk_minfree_setting")) {
                C13900cb c13900cb = new C13900cb(context.getApplicationContext(), z);
                c13900cb.A01 = null;
                c13900cb.A00 = context.getApplicationContext();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    ClassLoader classLoader = ((AbstractC13880cZ) c13900cb).A01;
                    if (classLoader != null) {
                        Class<?> clsLoadClass = classLoader.loadClass("com.android.server.am.ProcessList");
                        Object objNewInstance2 = null;
                        try {
                            Constructor<?> declaredConstructor = clsLoadClass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            objNewInstance2 = declaredConstructor.newInstance(null);
                        } catch (Throwable unused) {
                        }
                        c13900cb.A01 = objNewInstance2;
                        if (objNewInstance2 == null) {
                            Context context2 = c13900cb.A00;
                            try {
                                Constructor<?> declaredConstructor2 = clsLoadClass.getDeclaredConstructor(Context.class);
                                declaredConstructor2.setAccessible(true);
                                objNewInstance = declaredConstructor2.newInstance(context2);
                            } catch (Throwable unused2) {
                                objNewInstance = null;
                            }
                            c13900cb.A01 = objNewInstance;
                            if (objNewInstance != null) {
                                Field declaredField = clsLoadClass.getDeclaredField("mOomAdj");
                                c13900cb.A02 = declaredField;
                                declaredField.setAccessible(true);
                                Field declaredField2 = clsLoadClass.getDeclaredField("mOomMinFree");
                                c13900cb.A03 = declaredField2;
                                declaredField2.setAccessible(true);
                                Field declaredField3 = clsLoadClass.getDeclaredField("mOomMinFreeLow");
                                c13900cb.A05 = declaredField3;
                                declaredField3.setAccessible(true);
                                Field declaredField4 = clsLoadClass.getDeclaredField("mOomMinFreeHigh");
                                c13900cb.A04 = declaredField4;
                                declaredField4.setAccessible(true);
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                if (c13900cb.A01 != null && (field = c13900cb.A02) != null && c13900cb.A03 != null) {
                    try {
                        jSONObjectA15.put("mOomAdj", C13900cb.A00(c13900cb, field));
                        Field field2 = c13900cb.A03;
                        if (field2 != null) {
                            jSONObjectA15.put("mOomMinFree", C13900cb.A00(c13900cb, field2));
                        }
                        Field field3 = c13900cb.A05;
                        if (field3 != null) {
                            jSONObjectA15.put("mOomMinFreeLow", C13900cb.A00(c13900cb, field3));
                        }
                        Field field4 = c13900cb.A04;
                        if (field4 != null) {
                            jSONObjectA15.put("mOomMinFreeHigh", C13900cb.A00(c13900cb, field4));
                        }
                    } catch (Throwable unused4) {
                    }
                }
                string = jSONObjectA15.toString();
            } else if (str.equals("anr_timeout_setting")) {
                string = new C13890ca(context, z).A01();
            }
            if (string != null) {
                context.getSharedPreferences("services_system_config", 0).edit().putString(str, string).apply();
            }
        }
        return string;
    }
}
