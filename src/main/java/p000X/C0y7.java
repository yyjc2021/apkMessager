package p000X;

import android.content.Context;
import android.util.Log;
import java.io.File;

/* renamed from: X.0y7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0y7 {
    public static final File A00(Context context, boolean z) {
        return new File(context.getApplicationInfo().dataDir, z ? "insta_crash_remedy_log" : "remedy_log");
    }

    public final void A01(Context context, boolean z) {
        if (A00(context, z).delete()) {
            return;
        }
        Log.w("CrashLoopRemedyLog", AbstractC10760Rg.A1D("unable to delete remedy log, instaCrash: ", z));
    }
}
