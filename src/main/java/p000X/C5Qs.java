package p000X;

import android.app.ActivityThread;
import java.util.Map;

/* renamed from: X.5Qs, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Qs implements InterfaceC164107lb {
    @Override // p000X.InterfaceC164107lb
    public /* synthetic */ Map AGn() {
        return null;
    }

    @Override // p000X.InterfaceC164107lb
    public void BkW() {
        ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
        if (activityThreadCurrentActivityThread != null) {
            synchronized (activityThreadCurrentActivityThread) {
            }
        }
    }

    @Override // p000X.InterfaceC164107lb
    public String getName() {
        return "ActivityThreadWatchdog";
    }
}
