package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.internal.gtm.zzce;
import com.google.android.gms.internal.gtm.zzcf;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TWY implements ServiceConnection {
    public volatile zzce A00;
    public volatile boolean A01;
    public final /* synthetic */ C56682SRl A02;

    public TWY(C56682SRl c56682SRl) {
        this.A02 = c56682SRl;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C56682SRl c56682SRl;
        String interfaceDescriptor;
        zzce zzceVar;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("AnalyticsServiceConnection.onServiceConnected");
        }
        synchronized (this) {
            try {
                if (iBinder == null) {
                    TVA.A0F(this.A02, "Service connected with null binder", 6);
                    notifyAll();
                } else {
                    zzce zzceVar2 = null;
                    try {
                        interfaceDescriptor = iBinder.getInterfaceDescriptor();
                    } catch (RemoteException unused) {
                        c56682SRl = this.A02;
                        TVA.A0F(c56682SRl, "Service connect failed to get IAnalyticsService", 6);
                    }
                    if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.analytics.internal.IAnalyticsService");
                        if (iInterfaceQueryLocalInterface instanceof zzce) {
                            zzceVar = (zzce) iInterfaceQueryLocalInterface;
                        } else {
                            zzcf zzcfVar = new zzcf();
                            int iA03 = C0DX.A03(728595681);
                            zzcfVar.A00 = iBinder;
                            zzcfVar.A01 = "com.google.android.gms.analytics.internal.IAnalyticsService";
                            C0DX.A09(-1729265600, iA03);
                            C0DX.A09(301352018, C0DX.A03(-1913896335));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            zzceVar = zzcfVar;
                        }
                        zzceVar2 = zzceVar;
                        c56682SRl = this.A02;
                        TVA.A0F(c56682SRl, "Bound to IAnalyticsService interface", 2);
                        if (zzceVar2 == null) {
                            try {
                                C35021fC.A00().A02(((TVA) c56682SRl).A00.A00, c56682SRl.A00);
                            } catch (IllegalArgumentException unused2) {
                            }
                        } else if (this.A01) {
                            this.A00 = zzceVar2;
                        } else {
                            TVA.A0F(c56682SRl, "onServiceConnected received after the timeout limit", 5);
                            C58400TDc c58400TDcA0A = TVA.A0A(c56682SRl);
                            c58400TDcA0A.A02.submit(new RunnableC59680TvN(this, zzceVar2));
                        }
                    } else {
                        c56682SRl = this.A02;
                        c56682SRl.A0K("Got binder with a wrong descriptor", interfaceDescriptor);
                        C35021fC.A00().A02(((TVA) c56682SRl).A00.A00, c56682SRl.A00);
                    }
                }
            } finally {
                notifyAll();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("AnalyticsServiceConnection.onServiceDisconnected");
        }
        C58400TDc c58400TDcA0A = TVA.A0A(this.A02);
        c58400TDcA0A.A02.submit(new TvO(componentName, this));
    }
}
