package com.facebook.acra.criticaldata;

import android.content.Context;
import android.content.SharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class CriticalAppData {
    public static final String ACRA_CRITICAL_DATA_STORE = "acra_criticaldata_store";
    public static final String ADDITIONAL_PARAMS = "ADDITIONAL_PARAMS";
    public static final String CLIENT_USER_ID = "CLIENT_USER_ID";
    public static final String DEVICE_ID = "DEVICE_ID";
    public static final CriticalAppData INSTANCE = new CriticalAppData();
    public static final String IS_EMPLOYEE = "IS_EMPLOYEE";
    public static final String UNDERLYING_ACCOUNT_USER_ID = "UNDERLYING_ACCOUNT_USER_ID";
    public static final String USER_ID = "USER_ID";
    public static volatile UserChangeListener userChangeListener;

    public static final Map getAdditionalParamValues(Context context) {
        C24750yX.A0G(context, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        CriticalAppData criticalAppData = INSTANCE;
        Set additionalParamKeySet = criticalAppData.getAdditionalParamKeySet(context);
        if (additionalParamKeySet != null && !additionalParamKeySet.isEmpty()) {
            SharedPreferences sharedPreferences = criticalAppData.getSharedPreferences(context);
            Iterator it = additionalParamKeySet.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String string = sharedPreferences.getString(strA0h, "");
                if (string != null && string.length() != 0) {
                    mapA0w.put(strA0h, string);
                }
            }
        }
        return mapA0w;
    }

    public static final String getClientUserId(Context context) {
        C24750yX.A0G(context, 0);
        String string = INSTANCE.getSharedPreferences(context).getString(CLIENT_USER_ID, "");
        return string == null ? "" : string;
    }

    public static final String getDeviceId(Context context) {
        C24750yX.A0G(context, 0);
        String string = INSTANCE.getSharedPreferences(context).getString(DEVICE_ID, "");
        return string == null ? "" : string;
    }

    public static final String getUnderlyingAccountUserId(Context context) {
        C24750yX.A0G(context, 0);
        String string = INSTANCE.getSharedPreferences(context).getString(UNDERLYING_ACCOUNT_USER_ID, "-2");
        return string == null ? "-3" : string;
    }

    public static final String getUserId(Context context) {
        C24750yX.A0G(context, 0);
        String string = INSTANCE.getSharedPreferences(context).getString(USER_ID, "");
        return string == null ? "" : string;
    }

    public static final boolean isEmployee(Context context) {
        C24750yX.A0G(context, 0);
        return INSTANCE.getSharedPreferences(context).getBoolean(IS_EMPLOYEE, false);
    }

    public static final void setClientUserId(Context context, String str) {
        C24750yX.A0G(context, 0);
        if (str != null) {
            CriticalAppData criticalAppData = INSTANCE;
            if (str.equals(getUserId(context))) {
                return;
            }
            criticalAppData.getSharedPreferences(context).edit().putString(CLIENT_USER_ID, str).commit();
        }
    }

    public static final void setDeviceId(Context context, String str) {
        C24750yX.A0G(context, 0);
        if (str != null) {
            CriticalAppData criticalAppData = INSTANCE;
            if (str.equals(getDeviceId(context))) {
                return;
            }
            criticalAppData.getSharedPreferences(context).edit().putString(DEVICE_ID, str).commit();
        }
    }

    public static final void setUserAndDeviceId(Context context, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(str2, 2);
        if (str == null || str3 == null) {
            return;
        }
        CriticalAppData criticalAppData = INSTANCE;
        if (str.equals(getUserId(context)) && str3.equals(getDeviceId(context)) && z == isEmployee(context) && str2.equals(getUnderlyingAccountUserId(context))) {
            return;
        }
        criticalAppData.getSharedPreferences(context).edit().putString(USER_ID, str).putString(UNDERLYING_ACCOUNT_USER_ID, str2).putString(DEVICE_ID, str3).putBoolean(IS_EMPLOYEE, z).commit();
        criticalAppData.maybeNotifyDetector();
    }

    public static final void setUserChangeListener(UserChangeListener userChangeListener2) {
        C24750yX.A0G(userChangeListener2, 0);
        userChangeListener = userChangeListener2;
    }

    public static final void setUserId(Context context, String str, String str2) {
        C24750yX.A0H(context, 0, str2);
        if ((str == null || str.equals(getUserId(context))) && str2.equals(getUnderlyingAccountUserId(context))) {
            return;
        }
        CriticalAppData criticalAppData = INSTANCE;
        criticalAppData.getSharedPreferences(context).edit().putString(USER_ID, str).putString(UNDERLYING_ACCOUNT_USER_ID, str2).commit();
        criticalAppData.maybeNotifyDetector();
    }

    @NeverInline
    private final SharedPreferences getSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ACRA_CRITICAL_DATA_STORE, 0);
        C24750yX.A0C(sharedPreferences);
        return sharedPreferences;
    }

    private final void maybeNotifyDetector() {
        UserChangeListener userChangeListener2 = userChangeListener;
        if (userChangeListener2 != null) {
            userChangeListener2.userHasChanged();
        }
    }

    private final Set getAdditionalParamKeySet(Context context) {
        return getSharedPreferences(context).getStringSet(ADDITIONAL_PARAMS, null);
    }

    public static final void setUserAndDeviceId(Context context, String str, String str2, boolean z) {
        C24750yX.A0I(context, str);
        C24750yX.A0G(str2, 2);
        setUserAndDeviceId(context, str, "-1", str2, z);
    }

    public static final void setUserId(Context context, String str) {
        C24750yX.A0G(context, 0);
        setUserId(context, str, "");
    }
}
