package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: X.4jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC99044jx {
    public static void A00(BroadcastReceiver broadcastReceiver, Context context, Handler handler) {
        try {
            C03Z.A01(broadcastReceiver, context, new IntentFilter("com.facebook.analytics2.action.UPLOAD_JOB_RAN"), handler, null, false);
        } catch (RuntimeException e) {
            C18960nH.A0S(AbstractC76793hO.A00(349), e, "Registering receiver caused exception.");
        }
    }
}
