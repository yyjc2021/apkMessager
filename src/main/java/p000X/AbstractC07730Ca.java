package p000X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.common.dextricks.DexStore;
import dalvik.annotation.optimization.NeverInline;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ca */
/* loaded from: classes.dex */
public abstract class AbstractC07730Ca {
    public static final String A00 = AbstractC10760Rg.A0V("Null metadata in caller identity, API=", Build.VERSION.SDK_INT);

    @NeverInline
    public static C0H5 A00(Context context, Intent intent) {
        return A01(context, intent, null, DexStore.DAYS_TO_MS_FACTOR);
    }

    public static void A03(Context context, Intent intent, String str) throws C0FY, JSONException {
        String str2;
        try {
            intent.setExtrasClassLoader(context.getClassLoader());
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.setClassLoader(context.getClassLoader());
            try {
                String packageName = context.getPackageName();
                C24750yX.A0G(packageName, 1);
                str2 = AbstractC08370Ex.A02(context, packageName, 0).A03;
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                str2 = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            JSONObject jSONObject = new JSONObject();
            String strEncodeToString = null;
            try {
                jSONObject.put("t", Long.toString(jCurrentTimeMillis));
                jSONObject.put("r", Long.toString(jElapsedRealtime));
                if (str != null) {
                    jSONObject.put("d", str);
                }
                if (str2 != null) {
                    jSONObject.put("v", str2);
                }
                strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 11);
            } catch (UnsupportedEncodingException | JSONException unused2) {
            }
            AnonymousClass103 anonymousClass103 = new AnonymousClass103();
            anonymousClass103.A0A = strEncodeToString;
            anonymousClass103.A03 = new ComponentName(context, "com.facebook.invalid_class.f4c3b00c");
            PendingIntent pendingIntentA01 = anonymousClass103.A01(context, 0, 1140850688);
            if (pendingIntentA01 == null) {
                throw new C0FY("Failed to generate CallerInfo metadata.");
            }
            extras.putParcelable("_ci_", pendingIntentA01);
            intent.putExtras(extras);
        } catch (Exception e) {
            throw new C0FY(e);
        }
    }

    public static C0H5 A01(Context context, Intent intent, AnonymousClass119 anonymousClass119, int i) {
        String str;
        if (intent == null) {
            if (anonymousClass119 == null) {
                return null;
            }
            A04(anonymousClass119, "Null launching intent.", null);
            return null;
        }
        try {
            if (!intent.hasExtra("_ci_")) {
                if (anonymousClass119 != null) {
                    A04(anonymousClass119, "Missing caller identity intent extra.", null);
                }
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("_ci_");
            if (pendingIntent == null) {
                Bundle extras = intent.getExtras();
                if (extras == null || extras.get("_ci_") != null) {
                    if (anonymousClass119 == null) {
                        return null;
                    }
                    A04(anonymousClass119, "Caller identity extra is not a PendingIntent.", null);
                    return null;
                }
                if (anonymousClass119 == null) {
                    return null;
                }
                A04(anonymousClass119, "Null caller identity intent extra.", null);
                return null;
            }
            String creatorPackage = pendingIntent.getCreatorPackage();
            int creatorUid = pendingIntent.getCreatorUid();
            if (creatorPackage == null) {
                return null;
            }
            try {
                C061204t c061204tA02 = C0DR.A02(context, creatorPackage);
                C07740Cb c07740CbA01 = C0DR.A01(context, creatorPackage);
                C0EG c0egA00 = c07740CbA01.A00();
                if (c0egA00 == null) {
                    throw new C0OR(c07740CbA01.A02);
                }
                List list = c0egA00.A00;
                try {
                    str = (String) PendingIntent.class.getMethod("getTag", String.class).invoke(pendingIntent, "");
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    if (anonymousClass119 != null) {
                        A04(anonymousClass119, "Error extracting metadata from caller identity.", e);
                    }
                    str = null;
                }
                ApplicationInfo applicationInfo = C0DR.A01(context, creatorPackage).A00;
                int i2 = applicationInfo != null ? applicationInfo.flags : 0;
                if (str == null) {
                    String str2 = A00;
                    if (anonymousClass119 == null) {
                        return null;
                    }
                    A04(anonymousClass119, str2, null);
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 11), "UTF-8"));
                    String string = jSONObject.has("d") ? jSONObject.getString("d") : null;
                    String string2 = jSONObject.has("v") ? jSONObject.getString("v") : null;
                    long j = jSONObject.has("t") ? Long.parseLong(jSONObject.getString("t")) : -1L;
                    long j2 = jSONObject.has("r") ? Long.parseLong(jSONObject.getString("r")) : -1L;
                    long j3 = i;
                    if (System.currentTimeMillis() - j < j3 || SystemClock.elapsedRealtime() - j2 < j3) {
                        return new C0H5(string2, string, Collections.singletonList(creatorPackage), Collections.singletonList(c061204tA02), list, creatorUid, i2);
                    }
                    if (anonymousClass119 != null) {
                        A04(anonymousClass119, "Caller identity has expired.", null);
                    }
                    return null;
                } catch (UnsupportedEncodingException | IllegalArgumentException | JSONException e2) {
                    if (anonymousClass119 == null) {
                        return null;
                    }
                    A04(anonymousClass119, "Error parsing metadata from caller identity.", e2);
                    return null;
                }
            } catch (SecurityException e3) {
                if (anonymousClass119 == null) {
                    return null;
                }
                A04(anonymousClass119, "Failed to get signature.", e3);
                return null;
            }
        } catch (ClassCastException e4) {
            if (anonymousClass119 == null) {
                return null;
            }
            A04(anonymousClass119, "Failed to parse Intent extras, they are of wrong type.", e4);
            return null;
        }
    }

    public static void A04(AnonymousClass119 anonymousClass119, String str, Throwable th) {
        anonymousClass119.CqP("CallerInfoHelper", str, th);
    }

    public static void A02(Context context, Intent intent, AnonymousClass119 anonymousClass119, String str) {
        try {
            A03(context, intent, str);
        } catch (C0FY e) {
            anonymousClass119.CqP("CallerInfoHelper", "Error attaching caller info to Intent.", e);
        }
    }
}
