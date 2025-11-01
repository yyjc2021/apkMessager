package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.work.multiprocess.IWorkManagerImpl;
import androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy;
import androidx.work.multiprocess.RemoteWorkManagerClient;

/* loaded from: classes9.dex */
public final class NR9 implements ServiceConnection {
    public static final String A02 = C101804pE.A00("RemoteWMgr.Connection");
    public C45055LMw A00;
    public RemoteWorkManagerClient A01;

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        C101804pE.A01();
        AbstractC44814L6t.A1A(this.A00, "Binding died");
        this.A01.A02();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        C101804pE.A01();
        Log.e(A02, "Unable to bind to service");
        AbstractC44814L6t.A1A(this.A00, AnonymousClass001.A0Z(componentName, "Cannot bind to service ", AnonymousClass001.A0k()));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0025  */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        C101804pE.A01();
        if (iBinder == null) {
            obj = null;
        } else {
            Object objQueryLocalInterface = iBinder.queryLocalInterface(IWorkManagerImpl.A00);
            if (objQueryLocalInterface != null) {
                boolean z = objQueryLocalInterface instanceof IWorkManagerImpl;
                obj = objQueryLocalInterface;
                if (!z) {
                    IWorkManagerImpl$Stub$Proxy iWorkManagerImpl$Stub$Proxy = new IWorkManagerImpl$Stub$Proxy();
                    int iA03 = C0DX.A03(-1742607643);
                    iWorkManagerImpl$Stub$Proxy.A00 = iBinder;
                    C0DX.A09(1965372747, iA03);
                    obj = iWorkManagerImpl$Stub$Proxy;
                }
            }
        }
        C45055LMw c45055LMw = this.A00;
        Object obj2 = obj;
        if (obj == null) {
            obj2 = REH.A01;
        }
        if (REH.A00.A02(c45055LMw, obj2)) {
            REH.A02(c45055LMw);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C101804pE.A01();
        AbstractC44814L6t.A1A(this.A00, "Service disconnected");
        this.A01.A02();
    }
}
