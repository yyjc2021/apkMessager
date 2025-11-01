package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.3vA */
/* loaded from: classes3.dex */
public final class C83923vA {
    public final C0M4 A03 = new C271818c(114698);
    public final C0M4 A00 = new C271818c(65933);
    public final C0M4 A01 = new C271818c(65663);
    public final C0M4 A02 = C273518x.A00(131090);

    public static boolean A00(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Preconditions.checkNotNull(packageManager);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(C18Q.A07(AbstractC44809L6o.A00(54)), 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction(AbstractC44809L6o.A00(321));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            Preconditions.checkNotNull(activityInfo);
            intentA03.setPackage(((PackageItemInfo) activityInfo).packageName);
            if (packageManager.resolveService(intentA03, 0) != null) {
                arrayListA0t.add(resolveInfo);
            }
        }
        return !arrayListA0t.isEmpty();
    }

    public static boolean A01(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return false;
        }
        Uri data = intent.getData();
        if (!"fb-messenger".equals(data.getScheme())) {
            return false;
        }
        String authority = data.getAuthority();
        return !TextUtils.isEmpty(authority) && authority.equals("login");
    }

    public static boolean A02(Intent intent) {
        Uri data;
        if (intent != null && intent.getData() != null && (data = intent.getData()) != null) {
            try {
                String queryParameter = data.getQueryParameter("is_msite_sso_eligible");
                if (queryParameter != null) {
                    if (queryParameter.equals(ConstantsKt.CAMERA_ID_BACK)) {
                        return true;
                    }
                }
            } catch (UnsupportedOperationException unused) {
            }
        }
        return false;
    }

    public String A03() {
        String strBGI = ((FbSharedPreferences) this.A01.get()).BGI(AbstractC37941kT.A09, null);
        if (strBGI != null) {
            return C1J8.A00.A01(strBGI, Charset.forName("UTF-8")).toString().substring(0, 16);
        }
        return null;
    }

    public boolean A04(Intent intent) {
        if (!A01(intent)) {
            return false;
        }
        Uri data = intent.getData();
        Preconditions.checkNotNull(data);
        return (TextUtils.isEmpty(data.getQueryParameter("token")) || TextUtils.isEmpty(intent.getData().getQueryParameter("blob"))) ? false : true;
    }

    public boolean A05(Intent intent) {
        Uri data = intent.getData();
        if (data == null || !A01(intent)) {
            return false;
        }
        String queryParameter = data.getQueryParameter("client_key");
        String queryParameter2 = data.getQueryParameter("uid");
        String strBGI = ((FbSharedPreferences) this.A01.get()).BGI(AbstractC37941kT.A08, "");
        return (TextUtils.isEmpty(strBGI) || !strBGI.equals(queryParameter) || TextUtils.isEmpty(queryParameter2)) ? false : true;
    }
}
