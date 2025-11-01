package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.work.multiprocess.IListenableWorkerImpl;
import androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy;

/* loaded from: classes9.dex */
public final class NRD implements ServiceConnection {
    public static final String A01 = C101804pE.A00("ListenableWorkerImplSession");
    public final C45055LMw A00 = new C45055LMw();

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        C101804pE.A01();
        Log.w(A01, "Binding died");
        AbstractC44814L6t.A1A(this.A00, "Binding died");
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        C101804pE.A01();
        Log.e(A01, "Unable to bind to service");
        AbstractC44814L6t.A1A(this.A00, AnonymousClass001.A0Z(componentName, "Cannot bind to service ", AnonymousClass001.A0k()));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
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
            Object objQueryLocalInterface = iBinder.queryLocalInterface(IListenableWorkerImpl.A00);
            if (objQueryLocalInterface != null) {
                boolean z = objQueryLocalInterface instanceof IListenableWorkerImpl;
                obj = objQueryLocalInterface;
                if (!z) {
                    IListenableWorkerImpl$Stub$Proxy iListenableWorkerImpl$Stub$Proxy = new IListenableWorkerImpl$Stub$Proxy();
                    int iA03 = C0DX.A03(1831782174);
                    iListenableWorkerImpl$Stub$Proxy.A00 = iBinder;
                    C0DX.A09(-1197377167, iA03);
                    obj = iListenableWorkerImpl$Stub$Proxy;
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
        Log.w(A01, "Service disconnected");
        AbstractC44814L6t.A1A(this.A00, "Service disconnected");
    }
}
