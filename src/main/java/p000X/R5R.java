package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Handler;

/* loaded from: classes10.dex */
public abstract class R5R implements UAI {
    public final Handler A00 = AnonymousClass001.A09();

    @Override // p000X.UAI
    public boolean ABv(Context context, Intent intent, final ServiceConnection serviceConnection) {
        C24750yX.A0G(serviceConnection, 2);
        this.A00.postDelayed(new Runnable() { // from class: X.3X6
            public static final String __redex_internal_original_name = "FakeOEMStoreServiceBinderImpl$bindService$1";

            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onServiceConnected(new ComponentName("", ""), new Binder());
            }
        }, 500L);
        return true;
    }

    @Override // p000X.UAI
    public void DGT(Context context, ServiceConnection serviceConnection) {
    }
}
