package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes9.dex */
public final class NR2 implements ServiceConnection {
    public final /* synthetic */ NG8 A00;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        NG8 ng8 = this.A00;
        ng8.A05.A01("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        ng8.A01().post(new MDZ(iBinder, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        NG8 ng8 = this.A00;
        ng8.A05.A01("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        ng8.A01().post(new MDY(this));
    }
}
