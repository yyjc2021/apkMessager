package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService$Stub$Proxy;

/* loaded from: classes10.dex */
public final class P2A extends AbstractC59120TiX {
    @Override // p000X.UAI
    public /* bridge */ /* synthetic */ Object AC5(IBinder iBinder) {
        C24750yX.A0G(iBinder, 0);
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGalaxyStoreDownloadService)) {
            return iInterfaceQueryLocalInterface;
        }
        IGalaxyStoreDownloadService$Stub$Proxy iGalaxyStoreDownloadService$Stub$Proxy = new IGalaxyStoreDownloadService$Stub$Proxy();
        int iA03 = C0DX.A03(-995180281);
        iGalaxyStoreDownloadService$Stub$Proxy.A00 = iBinder;
        C0DX.A09(-2134208954, iA03);
        return iGalaxyStoreDownloadService$Stub$Proxy;
    }
}
