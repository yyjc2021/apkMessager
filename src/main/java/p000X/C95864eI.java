package p000X;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95864eI extends AbstractC23570vN {
    public static final IntentFilter A03;
    public final Handler A00;
    public final List A01;
    public final boolean A02;

    static {
        IntentFilter intentFilter = new IntentFilter();
        A03 = intentFilter;
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.intent.action.HDMI_PLUGGED");
        intentFilter.addAction("android.intent.action.PROXY_CHANGE");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95864eI(C0LY c0ly) {
        boolean z;
        super(c0ly);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A01 = arrayListA0t;
        this.A00 = c0ly.Aav();
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93744aC.A17(FbInjector.A00());
            if (C18N.A1X(C1CO.A08(), 36316787467431580L)) {
                arrayListA0t.add("setTaskDescription");
            }
            if (C18N.A1X(AbstractC93764aE.A0K(), 36316787465399945L)) {
                arrayListA0t.add("unregisterReceiver");
            }
            z = C18N.A1X(AbstractC93764aE.A0K(), 36316787467562654L);
        }
        this.A02 = z;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "AsyncActivityOperation";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (!this.A01.isEmpty() || this.A02) {
            AbstractC057302p.A01(new C50886OgN(this, 1));
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC057302p.A02("activity_client_controller");
            }
            AbstractC057302p.A02("activity_task");
            AbstractC057302p.A02("activity");
        }
    }
}
