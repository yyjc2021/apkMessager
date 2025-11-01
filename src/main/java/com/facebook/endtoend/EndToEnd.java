package com.facebook.endtoend;

import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12590aM;
import p000X.AnonymousClass001;
import p000X.C14280dL;
import p000X.C19240nj;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class EndToEnd {
    public static boolean A00;
    public static boolean A01;
    public static boolean A02;
    public static boolean A03;
    public static boolean A04;
    public static boolean A05;
    public static volatile JSONObject A06 = AnonymousClass001.A15();
    public static volatile boolean A07;
    public static volatile boolean A08;
    public static volatile Map A09;

    public static String A01(String str, boolean z, boolean z2) {
        if (!z2 && !isRunningEndToEndTest()) {
            return null;
        }
        String property = System.getProperty(str);
        if (property == null || property.equals("")) {
            String property2 = System.getProperty(AbstractC10760Rg.A0Z("fb.e2e.", str));
            if (property2 != null && !property2.equals("")) {
                return property2;
            }
            if (z) {
                try {
                    property = AbstractC12590aM.A02(str);
                    if (property.equals("")) {
                        String strA02 = AbstractC12590aM.A02(AbstractC10760Rg.A0Z("fb.e2e.", str));
                        if (!strA02.equals("")) {
                            return strA02;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            return null;
        }
        return property;
    }

    public static boolean A06(String str) {
        return "true".equals(A01(str, false, false));
    }

    public static C19240nj A00() throws NumberFormatException {
        JSONObject jSONObjectOptJSONObject;
        if (!isRunningEndToEndTest() || (jSONObjectOptJSONObject = A06.optJSONObject("auth_data")) == null) {
            return null;
        }
        try {
            Log.w("EndToEnd-Test", AnonymousClass001.A0Z(jSONObjectOptJSONObject, "Using auth data: ", AnonymousClass001.A0k()));
            C19240nj c19240nj = new C19240nj();
            c19240nj.A08 = jSONObjectOptJSONObject.getString("user_id");
            c19240nj.A00 = jSONObjectOptJSONObject.getString("access_token");
            c19240nj.A07 = C19240nj.A00("user_data", jSONObjectOptJSONObject);
            c19240nj.A01 = C19240nj.A00("admin_id", jSONObjectOptJSONObject);
            c19240nj.A02 = C19240nj.A00("admin_token", jSONObjectOptJSONObject);
            c19240nj.A04 = C19240nj.A00("session_cookies_string", jSONObjectOptJSONObject);
            c19240nj.A06 = C19240nj.A00("session_secret", jSONObjectOptJSONObject);
            c19240nj.A05 = C19240nj.A00("session_key", jSONObjectOptJSONObject);
            c19240nj.A09 = C19240nj.A00("username", jSONObjectOptJSONObject);
            c19240nj.A03 = C19240nj.A00("analytics_claim", jSONObjectOptJSONObject);
            C19240nj.A00("horizon_id", jSONObjectOptJSONObject);
            C19240nj.A00("horizon_token", jSONObjectOptJSONObject);
            C19240nj.A00("frl_account_id", jSONObjectOptJSONObject);
            C19240nj.A00("frl_access_token", jSONObjectOptJSONObject);
            String strA00 = C19240nj.A00("app_id", jSONObjectOptJSONObject);
            if (strA00 != null) {
                Long.parseLong(strA00, 10);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c19240nj;
        } catch (JSONException e) {
            Log.e("EndToEnd-Test", "Failed to parse auth data", e);
            return null;
        }
    }

    public static Map A02() {
        if (A09 == null) {
            A09 = AnonymousClass001.A0w();
            try {
                String strA01 = A01("sharedprefs", false, false);
                JSONObject jSONObject = (strA01 == null || strA01.length() <= 0) ? A06.has("sharedprefs") ? A06.getJSONObject("sharedprefs") : AnonymousClass001.A15() : new JSONObject(strA01);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    A09.put(strA0h, jSONObject.getJSONObject(strA0h));
                }
                if (!A09.isEmpty()) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Use E2E shared preferences overrides: ");
                    Log.w("EndToEnd-Test", AnonymousClass001.A0b(A09, sbA0k));
                }
            } catch (JSONException e) {
                throw new RuntimeException("Malformed json for shared preferences", e);
            }
        }
        return A09;
    }

    public static synchronized boolean A03() {
        if (!A02) {
            boolean zA07 = A07("fb.running_e2e_locally");
            A03 = zA07;
            if (zA07) {
                Log.w("EndToEnd-Test", "Is running E2E test locally");
            }
            A02 = true;
        }
        return A03;
    }

    public static synchronized boolean A04() {
        if (!A00) {
            boolean zEquals = "true".equals(AbstractC12590aM.A02("fb.running_mobilelab"));
            A04 = zEquals;
            if (zEquals) {
                Log.w("Mobilelab", "Is running Mobilelab test");
            }
            A00 = true;
        }
        return A04;
    }

    public static synchronized boolean A05() {
        if (!A01) {
            if (A07("fb.running_sapienz")) {
                Log.w("Sapienz", "Is running Sapienz test");
                A05 = true;
            }
            A01 = true;
        }
        return A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0016  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isRunningEndToEndTest() {
        if (!A07) {
            if (!A07("fb.running_e2e")) {
                boolean z = A07("persist.fb.running_e2e");
                A08 = z;
                if (A08) {
                    Log.w("EndToEnd-Test", "Is running E2E test");
                }
                A07 = true;
            }
        }
        return A08;
    }

    static {
        try {
            C14280dL.A00();
        } catch (IllegalStateException unused) {
        }
    }

    public static boolean A07(String str) {
        return "true".equals(AbstractC12590aM.A02(str)) || "true".equals(System.getProperty(str));
    }
}
