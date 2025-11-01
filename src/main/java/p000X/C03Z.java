package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* renamed from: X.03Z, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C03Z {
    public static final Intent A00(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intentFilter, 2);
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static final void A01(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter, Handler handler, String str, boolean z) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(broadcastReceiver, 1);
        C24750yX.A0G(intentFilter, 2);
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC058203a.A00(broadcastReceiver, context, intentFilter, handler, str, z);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        }
    }

    public static final void A02(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter, boolean z) {
        C24750yX.A0G(context, 0);
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC058203a.A01(broadcastReceiver, context, intentFilter, z);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter);
        }
    }
}
