package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: X.GJy */
/* loaded from: classes7.dex */
public final class C34363GJy {
    public static final G6z A02 = new G6z();
    public final C273418w A00 = C273318u.A00(101125);
    public final C273418w A01 = C273318u.A00(393);

    /* JADX WARN: Removed duplicated region for block: B:57:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(Context context, Intent intent, String str, String str2) {
        boolean z;
        PackageManager packageManager;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        C24750yX.A0H(context, 1, str);
        intent.putExtra("rtc_call_trigger", str2);
        C0M4 c0m4 = this.A00.A00;
        ((GQX) c0m4.get()).A02(intent);
        if (str.length() != 0 && A02.A00(str) && !((C208409uy) AbstractC272018e.A05(69445)).A00(context)) {
            this.A01.A0L();
            C24750yX.A0C(C0C4.A04(str));
            throw AnonymousClass001.A0R("launchForUri");
        }
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
        }
        if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.orca", 0)) == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled) {
            z = false;
        } else {
            int i = packageInfo.versionCode;
            if (i != 1) {
                if (i >= 211885951) {
                    C0FN c0fnA0B = C09a.A00().A0B();
                    z = true;
                    if (!new C0FN(c0fnA0B.A00, "MESSENGER_JOIN_REQUEST", c0fnA0B.A02, c0fnA0B.A03).A0B(context, intent)) {
                    }
                }
            }
        }
        GQX gqx = (GQX) c0m4.get();
        C24750yX.A0G(gqx, 0);
        gqx.A03(intent, z ? (short) 2 : (short) 3);
        return z;
    }
}
