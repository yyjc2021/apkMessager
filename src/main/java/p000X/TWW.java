package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes11.dex */
public final class TWW implements ServiceConnection {
    public final /* synthetic */ C60632oz A00;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C60632oz c60632oz = this.A00;
        c60632oz.A06.A03(AbstractC44809L6o.A00(268), componentName);
        c60632oz.A01().post(new SSI(iBinder, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C60632oz c60632oz = this.A00;
        c60632oz.A06.A03(AbstractC44809L6o.A00(269), componentName);
        c60632oz.A01().post(new SSH(this));
    }
}
