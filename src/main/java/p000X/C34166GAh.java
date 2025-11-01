package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* renamed from: X.GAh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34166GAh {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static Intent A00(C34166GAh c34166GAh, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setType("text/plain");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.TEXT", ((GS8) c34166GAh.A03.A00.get()).A04(str2));
        return intent;
    }

    public final boolean A01(String str) {
        Context context;
        if (str != null && str.length() != 0 && (context = this.A00) != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    if (packageManager.getApplicationInfo("com.instagram.android", 0).enabled) {
                        C0FN c0fnA0B = C09a.A00().A0B();
                        Intent intentA00 = A00(this, "android.intent.action.SEND", str);
                        intentA00.setPackage("com.instagram.android");
                        return C10C.A00(context, intentA00, c0fnA0B) != null;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }
}
