package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.facebook.forker.C0105SC;
import java.io.File;

/* renamed from: X.0eT */
/* loaded from: classes.dex */
public abstract class AbstractC14970eT {
    public static final File A00(Context context, int i) {
        C24750yX.A0G(context, 0);
        File fileA01 = A01(context, i);
        fileA01.mkdirs();
        return fileA01;
    }

    public static final File A01(Context context, int i) {
        String str;
        switch (i) {
            case 114712842:
                str = "lib-compressed";
                break;
            case 157877869:
                str = "app_secure_shared";
                break;
            case 194178138:
                str = "app_sigquit";
                break;
            case 211429074:
                str = "modules";
                break;
            case 343672752:
                str = "files/mqtt_analytics";
                break;
            case 345253467:
                str = "app_optsvc_analytics";
                break;
            case 372754419:
                str = "app_browser_proc_webview";
                break;
            case 486209204:
                str = "cache/browser_proc";
                break;
            case 998546933:
                str = "app_overtheair";
                break;
            case 1045170971:
                str = "app_qpl";
                break;
            case 1239662554:
                str = "app_light_prefs";
                break;
            case 1262619000:
                str = "app_analytics_beacon";
                break;
            case 1377433890:
                str = "cache/secure_shared";
                break;
            case 1436876361:
                str = "app_appcomponents";
                break;
            case 1543572765:
                str = "app_analytics";
                break;
            case 1672668047:
                str = "files/secure_shared";
                break;
            case 1819339815:
                str = "files/lib-ab";
                break;
            case 1832390025:
                str = "app_RiskyStartupConfig";
                break;
            case 1874789883:
                str = "app_minidumps";
                break;
            case C0105SC.android_fbapps_forker_tempdir /* 2101388817 */:
                str = "app_fb-forker-tmp";
                break;
            default:
                throw AbstractC10760Rg.A05("Storage config ", " not in startup registry.", i);
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return AnonymousClass001.A0F(AnonymousClass001.A0G(context.isDeviceProtectedStorage() ? applicationInfo.deviceProtectedDataDir : applicationInfo.dataDir), str);
    }
}
