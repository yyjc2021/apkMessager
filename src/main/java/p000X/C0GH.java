package p000X;

import android.content.Context;
import android.content.pm.ModuleInfo;
import android.content.pm.PackageManager;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GH, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0GH {
    public static void A00(Context context, C19700oY c19700oY) throws JSONException {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            List<ModuleInfo> installedModules = packageManager.getInstalledModules(0);
            JSONObject jSONObject = new JSONObject();
            Iterator<ModuleInfo> it = installedModules.iterator();
            while (it.hasNext()) {
                String packageName = it.next().getPackageName();
                if (packageName != null) {
                    try {
                        jSONObject.put(packageName, packageManager.getPackageInfo(packageName, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING).getLongVersionCode());
                    } catch (PackageManager.NameNotFoundException | JSONException unused) {
                    }
                }
            }
            c19700oY.A0A(AbstractC19630oQ.A7o, jSONObject.toString());
        }
    }
}
