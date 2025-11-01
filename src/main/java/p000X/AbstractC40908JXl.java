package p000X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: X.JXl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40908JXl {
    public BroadcastReceiver A00;
    public final /* synthetic */ HZ0 A01;

    public AbstractC40908JXl(HZ0 hz0) {
        this.A01 = hz0;
    }

    public void A00() {
        BroadcastReceiver broadcastReceiver = this.A00;
        if (broadcastReceiver != null) {
            try {
                this.A01.A0j.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.A00 = null;
        }
    }

    public void A01() {
        IntentFilter intentFilter;
        String str;
        A00();
        if (this instanceof C37357Hof) {
            intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            str = "android.intent.action.TIME_TICK";
        } else {
            intentFilter = new IntentFilter();
            str = "android.os.action.POWER_SAVE_MODE_CHANGED";
        }
        intentFilter.addAction(str);
        if (intentFilter.countActions() != 0) {
            BroadcastReceiver c37029HhO = this.A00;
            if (c37029HhO == null) {
                c37029HhO = new C37029HhO(this, 0);
                this.A00 = c37029HhO;
            }
            this.A01.A0j.registerReceiver(c37029HhO, intentFilter);
        }
    }
}
