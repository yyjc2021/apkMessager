package p000X;

import android.content.Context;
import android.os.Build;
import android.util.Log;

/* renamed from: X.Jam, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41015Jam {
    public static synchronized void A00(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Build.FINGERPRINT.contains("vbox");
        context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        context.getPackageName();
        Log.e("Flipper", "Attempted to initialize in non-internal build");
    }
}
