package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.IMultiInstanceInvalidationService$Stub$Proxy;
import com.facebook.rtc.notification.RtcNotificationForegroundService;

/* renamed from: X.97d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class ServiceConnectionC1927597d implements ServiceConnection {

    /* renamed from: $t */
    public final int f652$t;
    public final Object A00;

    public ServiceConnectionC1927597d(Object obj, int i) {
        this.f652$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.room.IMultiInstanceInvalidationService] */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IMultiInstanceInvalidationService$Stub$Proxy iMultiInstanceInvalidationService$Stub$Proxy;
        if (this.f652$t != 0) {
            if (iBinder == null) {
                throw AnonymousClass001.A0O();
            }
            BinderC185818oc binderC185818oc = (BinderC185818oc) iBinder;
            C185578o2 c185578o2 = (C185578o2) this.A00;
            c185578o2.A03 = binderC185818oc;
            RtcNotificationForegroundService rtcNotificationForegroundService = binderC185818oc.A00;
            if (rtcNotificationForegroundService != null) {
                rtcNotificationForegroundService.A03 = c185578o2.A0O;
            }
            c185578o2.A08 = false;
            AbstractC186988qx abstractC186988qx = c185578o2.A02;
            if (abstractC186988qx != null) {
                C185578o2.A01(abstractC186988qx, c185578o2, true, false);
                return;
            }
            return;
        }
        C24750yX.A0G(iBinder, 1);
        CXd cXd = (CXd) this.A00;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMultiInstanceInvalidationService.A00);
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationService)) {
            IMultiInstanceInvalidationService$Stub$Proxy iMultiInstanceInvalidationService$Stub$Proxy2 = new IMultiInstanceInvalidationService$Stub$Proxy();
            int iA03 = C0DX.A03(-396995716);
            iMultiInstanceInvalidationService$Stub$Proxy2.A00 = iBinder;
            C0DX.A09(-1206808893, iA03);
            iMultiInstanceInvalidationService$Stub$Proxy = iMultiInstanceInvalidationService$Stub$Proxy2;
        } else {
            iMultiInstanceInvalidationService$Stub$Proxy = (IMultiInstanceInvalidationService) iInterfaceQueryLocalInterface;
        }
        cXd.A04 = iMultiInstanceInvalidationService$Stub$Proxy;
        if (iMultiInstanceInvalidationService$Stub$Proxy != null) {
            try {
                cXd.A00 = iMultiInstanceInvalidationService$Stub$Proxy.CmA(cXd.A03, cXd.A07);
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f652$t == 0) {
            ((CXd) this.A00).A04 = null;
            return;
        }
        C185578o2 c185578o2 = (C185578o2) this.A00;
        BinderC185818oc binderC185818oc = c185578o2.A03;
        if (binderC185818oc != null) {
            binderC185818oc.A00 = null;
        }
        c185578o2.A03 = null;
        c185578o2.A08 = false;
    }
}
