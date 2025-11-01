package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import com.facebook.oxygen.preloads.sdk.firstparty.settings.TosAcceptedFlag;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3MW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MW {
    public Context A00;
    public C3Bm A01;
    public C60152oA A02;
    public String A03;
    public HashMap A05 = AnonymousClass001.A0w();
    public HashMap A04 = AnonymousClass001.A0w();

    public C3MW(Context context) throws PackageManager.NameNotFoundException {
        String str;
        String str2;
        int iValueOf;
        Bundle bundle;
        Cursor cursorA01;
        int columnIndex;
        this.A00 = context;
        C60002nv c60002nv = new C60002nv(context, context.getPackageManager());
        this.A02 = c60002nv.A00();
        this.A01 = c60002nv.A02.A00();
        HashMap map = this.A05;
        C60152oA c60152oA = this.A02;
        map.put(AbstractC56223RyW.A00(163), String.valueOf(c60152oA.A06));
        map.put("is_operational", String.valueOf(c60152oA.A05));
        map.put("fpp_sdk_type", String.valueOf(A00(c60152oA.A02)));
        map.put("fpp_sdk_algorithm", String.valueOf(3));
        Set set = c60152oA.A04;
        if (!set.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(((EnumC83293td) it.next()).name());
            }
            this.A04.put("fpp_issues", arrayListA0t);
        }
        List list = c60152oA.A03;
        if (!list.isEmpty()) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayListA0t2.add(A00(((C60152oA) it2.next()).A02));
            }
            this.A04.put("fpp_alternative_sdk_types", arrayListA0t2);
        }
        UserHandle userHandleMyUserHandle = Process.myUserHandle();
        UserManager userManager = (UserManager) this.A00.getSystemService("user");
        if (userManager != null) {
            long serialNumberForUser = userManager.getSerialNumberForUser(userHandleMyUserHandle);
            if (serialNumberForUser > 0) {
                this.A05.put("user_id", Long.toString(serialNumberForUser));
            }
        }
        C50d c50dA00 = C50c.A00(this.A00);
        HashMap map2 = this.A05;
        map2.put("tos_should_accept", String.valueOf(c50dA00.A01));
        map2.put("tos_should_show_explicit", String.valueOf(c50dA00.A02));
        C60112o6 c60112o6 = this.A02.A00;
        HashMap map3 = this.A05;
        if (c60112o6 == null) {
            map3.put("app_manager_state", A02(C0RG.A00));
        } else {
            map3.put("app_manager_sdk_level", String.valueOf(c60112o6.A01));
            map3.put("app_manager_state", A02(c60112o6.A07 ? C0RG.A0C : C0RG.A01));
            switch (c60112o6.A05.intValue()) {
                case 0:
                    str = "APP_MANAGER_OLD_SIGN";
                    break;
                case 1:
                    str = "APP_MANAGER_NEW_SIGN";
                    break;
                case 2:
                    str = "APP_MANAGER_UPDATE_ONLY_SIGN";
                    break;
                default:
                    str = "APP_MANAGER_UNKNOWN_SIGN";
                    break;
            }
            map3.put("app_manager_type", str);
            map3.put("app_manager_origin", A01(c60112o6.A03));
            map3.put("app_manager_version_code", String.valueOf(c60112o6.A02));
            switch (c60112o6.A04.intValue()) {
                case 0:
                    str2 = "STANDARD";
                    break;
                case 1:
                    str2 = "PRIVATE_SPACE";
                    break;
                default:
                    str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
            }
            map3.put("app_manager_install_space", str2);
        }
        C60142o9 c60142o9 = this.A02.A01;
        HashMap map4 = this.A05;
        if (c60142o9 == null) {
            map4.put("installer_state", A02(C0RG.A00));
        } else {
            map4.put("installer_sdk_level", String.valueOf(c60142o9.A00));
            map4.put("installer_state", A02(c60142o9.A05 ? C0RG.A0C : C0RG.A01));
            map4.put("installer_type", c60142o9.A02.name());
            map4.put("installer_origin", A01(c60142o9.A03));
            map4.put("installer_version_code", String.valueOf(c60142o9.A01));
        }
        C3Bm c3Bm = this.A01;
        HashMap map5 = this.A05;
        if (c3Bm == null) {
            map5.put("facebook_services_state", A02(C0RG.A00));
        } else {
            map5.put("facebook_services_state", A02(c3Bm.A04 ? C0RG.A0C : C0RG.A01));
            map5.put("facebook_services_origin", A01(c3Bm.A01));
            map5.put("facebook_services_version_code", String.valueOf(c3Bm.A00));
            map5.put("facebook_services_operational", String.valueOf(c3Bm.A03));
            Set set2 = c3Bm.A02;
            if (!set2.isEmpty()) {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it3 = set2.iterator();
                while (it3.hasNext()) {
                    arrayListA0t3.add(((EnumC83293td) it3.next()).name());
                }
                this.A04.put("facebook_services_issues", arrayListA0t3);
            }
        }
        C60112o6 c60112o62 = this.A02.A00;
        if (c60112o62 != null && c60112o62.A07 && c60112o62.A01 >= 10) {
            cursorA01 = null;
            try {
                try {
                    cursorA01 = C09J.A01(this.A00.getContentResolver(), C3G4.A00, null, null, null, null, 1299861163);
                } catch (SecurityException unused) {
                    if (cursorA01 != null) {
                    }
                }
                if (cursorA01 != null) {
                    if (cursorA01.moveToFirst()) {
                        int columnIndex2 = cursorA01.getColumnIndex("device_id");
                        if (columnIndex2 >= 0) {
                            this.A03 = cursorA01.getString(columnIndex2);
                        }
                        int columnIndex3 = cursorA01.getColumnIndex("partner_id");
                        if (columnIndex3 >= 0) {
                            this.A05.put("partner_id", cursorA01.getString(columnIndex3));
                        }
                        int columnIndex4 = cursorA01.getColumnIndex("is_restricted");
                        if (columnIndex4 >= 0) {
                            this.A05.put("is_restricted", cursorA01.getString(columnIndex4));
                        }
                    }
                    cursorA01.close();
                }
            } finally {
                if (cursorA01 != null) {
                    cursorA01.close();
                }
            }
        }
        PackageManager packageManager = this.A00.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.meta.testing", 192);
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr != null && signatureArr.length == 1 && C3FP.A00.equals(signatureArr[0])) {
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null) {
                        iValueOf = 0;
                    } else {
                        iValueOf = Integer.valueOf(bundle.getInt("com.meta.testing.group", 0));
                        if (iValueOf != null) {
                        }
                    }
                    C18N.A1K(iValueOf, "preloads_stub_growth_exp_group", this.A05);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        Context context2 = this.A00;
        PackageManager packageManager2 = context2.getPackageManager();
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && packageManager2 != null) {
            try {
                this.A05.put("app_update_owner", packageManager2.getInstallSourceInfo(context2.getPackageName()).getUpdateOwnerPackageName());
            } catch (PackageManager.NameNotFoundException unused3) {
            }
        }
        Context context3 = this.A00;
        PackageManager packageManager3 = context3.getPackageManager();
        if (packageManager3 != null) {
            try {
                String installerPackageName = i < 30 ? packageManager3.getInstallerPackageName(context3.getPackageName()) : packageManager3.getInstallSourceInfo(context3.getPackageName()).getInstallingPackageName();
                if (installerPackageName != null) {
                    this.A05.put("last_installer", installerPackageName);
                }
            } catch (Throwable unused4) {
            }
        }
        try {
            HashMap map6 = this.A05;
            map6.put("google_play_availability", String.valueOf(GoogleApiAvailability.A00.A05(this.A00, 12451000)));
            PackageManager packageManager4 = this.A00.getPackageManager();
            boolean z = false;
            if (packageManager4 != null) {
                try {
                    z = packageManager4.getApplicationInfo("com.android.vending", 0).enabled;
                } catch (Throwable unused5) {
                }
            }
            map6.put("google_play_enabled", String.valueOf(z));
        } catch (Throwable unused6) {
        }
        int componentEnabledSetting = -1;
        try {
            Context context4 = this.A00;
            PackageManager packageManager5 = context4.getPackageManager();
            if (packageManager5 != null) {
                componentEnabledSetting = packageManager5.getComponentEnabledSetting(new ComponentName(context4, (Class<?>) TosAcceptedFlag.class));
            }
        } catch (Throwable unused7) {
        }
        this.A05.put("tos_accepted_flag_component_enabled", String.valueOf(componentEnabledSetting));
        cursorA01 = null;
        try {
            cursorA01 = C09J.A01(this.A00.getContentResolver(), C3G4.A02, null, null, null, null, 28589476);
        } catch (SecurityException | JSONException unused8) {
            if (cursorA01 == null) {
                return;
            }
        }
        if (cursorA01 != null) {
            if (cursorA01.moveToFirst() && (columnIndex = cursorA01.getColumnIndex("attribution_json")) >= 0) {
                String string = cursorA01.getString(columnIndex);
                HashMap map7 = this.A05;
                map7.put("attribution_json", string);
                if (string != null) {
                    JSONObject jSONObjectA18 = C18N.A18(string);
                    String strOptString = jSONObjectA18.optString("attribution");
                    String strOptString2 = jSONObjectA18.optString("persistent_restricted_mode_bitmask");
                    String strOptString3 = jSONObjectA18.optString("first_sim_mccmnc");
                    String strOptString4 = jSONObjectA18.optString("latest_sim_mccmnc");
                    map7.put("attribution", strOptString);
                    map7.put("persistent_restricted_mode_bitmask", strOptString2);
                    map7.put("first_sim_mccmnc", strOptString3);
                    map7.put("latest_sim_mccmnc", strOptString4);
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("attribution", strOptString);
                    jSONObjectA15.put("persistent_restricted_mode_bitmask", strOptString2);
                    jSONObjectA15.put("first_sim_mccmnc", strOptString3);
                    jSONObjectA15.put("latest_sim_mccmnc", strOptString4);
                    map7.put("attribution_for_payout_json", jSONObjectA15.toString());
                }
            }
        }
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "FACEBOOK_PRELOAD_PROGRAM";
            case 2:
                return "DEPRECATED_FACEBOOK_DEVICE_OWNER";
            case 3:
                return "OCULUS";
            case 4:
                return "TRITIUM";
            default:
                return "NONE";
        }
    }

    public static String A01(Integer num) {
        return 1 - num.intValue() != 0 ? "PRELOADED" : "SIDELOADED";
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "MISSING";
            case 1:
                return "DISABLED";
            default:
                return "ACTIVE";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03() throws Throwable {
        boolean z;
        Cursor cursorA01;
        int columnIndex;
        String string = this.A03;
        if (string == null) {
            C60112o6 c60112o6 = this.A02.A00;
            if (c60112o6 == null || !c60112o6.A07) {
                z = false;
                string = null;
                if (z) {
                    try {
                        cursorA01 = C09J.A01(this.A00.getContentResolver(), C3G4.A01, null, null, null, null, 1273245501);
                    } catch (SecurityException unused) {
                        cursorA01 = null;
                    } catch (Throwable th) {
                        th = th;
                        cursorA01 = null;
                    }
                    if (cursorA01 != null) {
                        try {
                            if (cursorA01.moveToFirst() && (columnIndex = cursorA01.getColumnIndex("attribution_json")) >= 0) {
                                string = cursorA01.getString(columnIndex);
                            }
                        } catch (SecurityException unused2) {
                            if (cursorA01 != null) {
                                cursorA01.close();
                            }
                            return string;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorA01 != null) {
                                cursorA01.close();
                            }
                            throw th;
                        }
                        cursorA01.close();
                    }
                }
            } else {
                z = true;
                if (c60112o6.A01 < 6) {
                }
                string = null;
                if (z) {
                }
            }
        }
        return string;
    }
}
