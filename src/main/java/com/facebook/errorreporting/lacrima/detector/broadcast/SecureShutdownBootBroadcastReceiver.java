package com.facebook.errorreporting.lacrima.detector.broadcast;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Iterator;
import p000X.AbstractC23000uN;
import p000X.C07750Cc;
import p000X.C0L5;
import p000X.C0O0;
import p000X.C0v3;
import p000X.C10040Nz;
import p000X.C18960nH;
import p000X.C20850qf;

/* loaded from: classes.dex */
public class SecureShutdownBootBroadcastReceiver extends C07750Cc {
    public static File A00;

    @NeverInline
    public SecureShutdownBootBroadcastReceiver() {
        super(new C10040Nz(), new C0O0());
    }

    public void A06(Context context, C0v3 c0v3) {
        try {
            C20850qf.A00(context).A02("last_device_shutdown_s", Long.toString(0L));
            A00 = c0v3.A02();
            Iterator it = ((C0L5) this).A00.iterator();
            while (it.hasNext()) {
                IntentFilter intentFilter = (IntentFilter) it.next();
                if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
                    context.registerReceiver(this, intentFilter);
                } else {
                    context.registerReceiver(this, intentFilter, 2);
                }
            }
        } catch (Throwable th) {
            AbstractC23000uN.A00().C3q("SecureShutdownBootBroadcastReceiverStart", th, null);
            C18960nH.A0J("lacrima", "SecureShutdownBootBroadcastReceiver failed", th);
        }
    }
}
