package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes9.dex */
public final class NR4 implements ServiceConnection {
    public final /* synthetic */ NFU A00;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        NFU nfu = this.A00;
        nfu.A06.A00("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        nfu.A01().post(new MDr(iBinder, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        NFU nfu = this.A00;
        nfu.A06.A00("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        nfu.A01().post(new MDp(this));
    }
}
