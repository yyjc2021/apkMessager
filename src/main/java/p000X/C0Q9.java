package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.facebook.push.fbns.ipc.IFbnsAIDLService;
import com.facebook.push.fbns.ipc.IFbnsAIDLService$Stub$Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.0Q9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Q9 {
    public int A00;
    public IFbnsAIDLService A01;
    public Integer A02;
    public final Context A03;
    public final ServiceConnection A04;
    public final ExecutorService A05;

    public C0Q9(Context context) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(5);
        this.A01 = null;
        this.A02 = C0RG.A00;
        this.A00 = 0;
        this.A04 = new ServiceConnection() { // from class: X.0QA
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [com.facebook.push.fbns.ipc.IFbnsAIDLService] */
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                IFbnsAIDLService$Stub$Proxy iFbnsAIDLService$Stub$Proxy;
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    C18960nH.A0E("FbnsAIDLClientManager", "This operation should be run on UI thread");
                }
                C0Q9 c0q9 = this.A00;
                if (iBinder == null) {
                    iFbnsAIDLService$Stub$Proxy = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.push.fbns.ipc.IFbnsAIDLService");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFbnsAIDLService)) {
                        IFbnsAIDLService$Stub$Proxy iFbnsAIDLService$Stub$Proxy2 = new IFbnsAIDLService$Stub$Proxy();
                        int iA03 = C0DX.A03(502217712);
                        iFbnsAIDLService$Stub$Proxy2.A00 = iBinder;
                        C0DX.A09(1131072382, iA03);
                        iFbnsAIDLService$Stub$Proxy = iFbnsAIDLService$Stub$Proxy2;
                    } else {
                        iFbnsAIDLService$Stub$Proxy = (IFbnsAIDLService) iInterfaceQueryLocalInterface;
                    }
                }
                synchronized (c0q9) {
                    c0q9.A01 = iFbnsAIDLService$Stub$Proxy;
                    c0q9.A02 = C0RG.A0C;
                    c0q9.notifyAll();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    C18960nH.A0E("FbnsAIDLClientManager", "This operation should be run on UI thread");
                }
                C0Q9 c0q9 = this.A00;
                synchronized (c0q9) {
                    c0q9.A01 = null;
                    c0q9.A02 = C0RG.A00;
                }
            }
        };
        this.A03 = context;
        this.A05 = executorServiceNewFixedThreadPool;
    }

    public static void A00(C0Q9 c0q9) {
        synchronized (c0q9) {
            int i = c0q9.A00 - 1;
            c0q9.A00 = i;
            if (i == 0) {
                c0q9.A01 = null;
                c0q9.A02 = C0RG.A00;
                c0q9.A03.unbindService(c0q9.A04);
            }
        }
        Thread.currentThread().getId();
    }

    public void finalize() {
        int iA03 = C0DX.A03(-159149713);
        this.A05.shutdown();
        C0DX.A09(1194522284, iA03);
    }
}
