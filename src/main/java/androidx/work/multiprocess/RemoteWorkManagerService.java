package androidx.work.multiprocess;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000X.AbstractC07770Ce;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101914pP;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class RemoteWorkManagerService extends Service {
    public IBinder A00;

    static {
        C101804pE.A00("RemoteWorkManagerService");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C101804pE.A01();
        return this.A00;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1738493411);
        int iA04 = C0DX.A04(-636072557);
        super.onCreate();
        RemoteWorkManagerImpl remoteWorkManagerImpl = new RemoteWorkManagerImpl();
        int iA03 = C0DX.A03(852259783);
        remoteWorkManagerImpl.A00 = C101914pP.A00(this);
        C0DX.A09(175402001, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = remoteWorkManagerImpl;
        C0DX.A0A(-4323567, iA04);
        AbstractC07770Ce.A02(-1764873184, iA00);
    }
}
