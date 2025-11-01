package p000X;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* renamed from: X.MfD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47264MfD {
    public static void A00(Intent intent, Context context) {
        if (intent != null) {
            if (C18M.A00(1156).equals(intent.getAction())) {
                try {
                    NFG.A00(context).A01();
                } catch (IllegalStateException | SecurityException e) {
                    Log.e("IsManagedAppCacheService", "onHandleIntent() isManagedForceQuery failed", e);
                }
            }
        }
    }
}
