package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GQA {
    public final C0M4 A01 = C271818c.A00(16518);
    public final Context A00 = FbInjector.A00();

    public static final GQA A00() {
        return new GQA();
    }

    public static void A01(GQA gqa, String str, JSONObject jSONObject, String[] strArr) {
        Integer num;
        String str2;
        if (str != null) {
            try {
                jSONObject.put("target_package_name", str);
            } catch (JSONException unused) {
                return;
            }
        }
        for (String str3 : strArr) {
            String strA0Z = AbstractC10760Rg.A0Z("install_status_", str3);
            try {
                PackageManager packageManager = gqa.A00.getPackageManager();
                Preconditions.checkNotNull(packageManager);
                num = packageManager.getPackageInfo(str3, 0).versionCode > 1 ? C0RG.A00 : C0RG.A01;
            } catch (PackageManager.NameNotFoundException unused2) {
                num = C0RG.A0C;
            }
            switch (num.intValue()) {
                case 0:
                    str2 = "full";
                    break;
                case 1:
                    str2 = "stub";
                    break;
                default:
                    str2 = "not_installed";
                    break;
            }
            jSONObject.put(strA0Z, str2);
        }
    }

    public void A02(String str, String str2, String str3, JSONObject jSONObject, String[] strArr, long j) {
        boolean z;
        A01(this, str3, jSONObject, strArr);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A01), C18M.A00(1954));
        if (c62112rgA0A.isSampled()) {
            ECJ.A11(c62112rgA0A, Long.valueOf(j), jSONObject, str, str2);
            Context context = this.A00;
            GLz.A00(context, c62112rgA0A);
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(str3, 0).applicationInfo;
                Preconditions.checkNotNull(applicationInfo);
                z = applicationInfo.enabled;
            } catch (PackageManager.NameNotFoundException unused) {
                z = true;
            }
            c62112rgA0A.A5N("is_app_enabled_in_oxygen", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }
}
