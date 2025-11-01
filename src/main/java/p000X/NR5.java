package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub$Proxy;

/* loaded from: classes9.dex */
public final class NR5 implements ServiceConnection {
    public final C48344Mzh A00;
    public final /* synthetic */ C48081MtI A01;

    public NR5(C48081MtI c48081MtI, C48344Mzh c48344Mzh) {
        this.A01 = c48081MtI;
        this.A00 = c48344Mzh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.finsky.externalreferrer.IGetInstallReferrerService] */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IGetInstallReferrerService$Stub$Proxy iGetInstallReferrerService$Stub$Proxy;
        C48081MtI c48081MtI = this.A01;
        if (iBinder == null) {
            iGetInstallReferrerService$Stub$Proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService)) {
                IGetInstallReferrerService$Stub$Proxy iGetInstallReferrerService$Stub$Proxy2 = new IGetInstallReferrerService$Stub$Proxy();
                int iA03 = C0DX.A03(1802072860);
                iGetInstallReferrerService$Stub$Proxy2.A00 = iBinder;
                C0DX.A09(-2002729854, iA03);
                iGetInstallReferrerService$Stub$Proxy = iGetInstallReferrerService$Stub$Proxy2;
            } else {
                iGetInstallReferrerService$Stub$Proxy = (IGetInstallReferrerService) iInterfaceQueryLocalInterface;
            }
        }
        c48081MtI.A03 = iGetInstallReferrerService$Stub$Proxy;
        c48081MtI.A00 = 2;
        this.A00.A00();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        AbstractC44813L6s.A1A("Install Referrer service disconnected.");
        C48081MtI c48081MtI = this.A01;
        c48081MtI.A03 = null;
        c48081MtI.A00 = 0;
    }
}
