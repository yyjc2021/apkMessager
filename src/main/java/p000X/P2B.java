package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.xiaomi.market.IMarketDownloadService;
import com.xiaomi.market.IMarketDownloadService$Stub$Proxy;

/* loaded from: classes10.dex */
public final class P2B extends AbstractC59120TiX {
    @Override // p000X.UAI
    public /* bridge */ /* synthetic */ Object AC5(IBinder iBinder) {
        C24750yX.A0G(iBinder, 0);
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.market.IMarketDownloadService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMarketDownloadService)) {
            return iInterfaceQueryLocalInterface;
        }
        IMarketDownloadService$Stub$Proxy iMarketDownloadService$Stub$Proxy = new IMarketDownloadService$Stub$Proxy();
        int iA03 = C0DX.A03(-295278860);
        iMarketDownloadService$Stub$Proxy.A00 = iBinder;
        C0DX.A09(202321257, iA03);
        return iMarketDownloadService$Stub$Proxy;
    }
}
