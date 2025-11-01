package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;

/* loaded from: classes9.dex */
public final class NR7 implements ServiceConnection {

    /* renamed from: $t */
    public final int f2807$t;
    public final Object A00;

    public NR7(Object obj, int i) {
        this.f2807$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.facebook.browser.lite.ipc.BrowserLiteCallback] */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        BrowserLiteCallback.Stub.Proxy proxy;
        if (this.f2807$t != 0) {
            ((LHc) iBinder).A00.A01 = new C49623Nrj(this);
            return;
        }
        NOT not = (NOT) this.A00;
        if (iBinder == null) {
            proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.browser.lite.ipc.BrowserLiteCallback");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof BrowserLiteCallback)) {
                BrowserLiteCallback.Stub.Proxy proxy2 = new BrowserLiteCallback.Stub.Proxy();
                int iA03 = C0DX.A03(1327775068);
                proxy2.A00 = iBinder;
                C0DX.A09(-138292883, iA03);
                proxy = proxy2;
            } else {
                proxy = (BrowserLiteCallback) iInterfaceQueryLocalInterface;
            }
        }
        not.A04 = proxy;
        C22I c22i = not.A05;
        if (c22i != null) {
            c22i.A05(proxy);
        }
        NOT.A01(new LU5(not, 1), not);
        synchronized (not) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f2807$t == 0) {
            NOT not = (NOT) this.A00;
            synchronized (not) {
            }
            not.A05 = null;
        }
    }
}
