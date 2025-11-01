package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.fbservice.service.BlueServiceLogic;

/* loaded from: classes9.dex */
public final class NR1 implements ServiceConnection {
    public final /* synthetic */ NOz A00;

    public NR1(NOz nOz) {
        this.A00 = nOz;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        NOz nOz = this.A00;
        if (nOz.A0L) {
            return;
        }
        nOz.A0D = BlueServiceLogic.A01(iBinder);
        NOz.A02(nOz);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        NOz nOz = this.A00;
        nOz.A0D = null;
        nOz.A0N = false;
    }
}
