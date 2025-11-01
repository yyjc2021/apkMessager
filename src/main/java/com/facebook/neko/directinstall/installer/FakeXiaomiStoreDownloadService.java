package com.facebook.neko.directinstall.installer;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.xiaomi.market.IDownloadCallback;
import com.xiaomi.market.IMarketDownloadService;
import p000X.AbstractC52805Pth;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.P2D;

/* loaded from: classes10.dex */
public final class FakeXiaomiStoreDownloadService extends Binder implements IMarketDownloadService {
    public IDownloadCallback A00;
    public String A01;
    public final AbstractC52805Pth A02;

    public FakeXiaomiStoreDownloadService(int i) {
        int iA03 = C0DX.A03(-2086013564);
        attachInterface(this, "com.xiaomi.market.IMarketDownloadService");
        C0DX.A09(-923934261, iA03);
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean ADw(String str) {
        int iA03 = C0DX.A03(-766254722);
        int iA032 = C0DX.A03(-1537892000);
        this.A01 = null;
        this.A00 = null;
        C0DX.A09(-2048853029, iA032);
        C0DX.A09(-1028624088, iA03);
        return true;
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean API(Bundle bundle) {
        int iA03 = C0DX.A03(-1574708869);
        if (bundle == null) {
            C0DX.A09(-2099745228, iA03);
            return false;
        }
        this.A01 = bundle.getString("packageName");
        this.A02.A00();
        C0DX.A09(-165940769, iA03);
        return true;
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public int AWi() {
        C0DX.A09(38506948, C0DX.A03(-386961383));
        return 1;
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean BW7() {
        C0DX.A09(-302789340, C0DX.A03(-1311441955));
        return true;
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean CmG(IDownloadCallback iDownloadCallback) {
        int iA03 = C0DX.A03(984874151);
        this.A00 = iDownloadCallback;
        C0DX.A09(-2068447587, iA03);
        return true;
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean DGI(IDownloadCallback iDownloadCallback) {
        int iA03 = C0DX.A03(96305412);
        this.A00 = null;
        C0DX.A09(-1960604056, iA03);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1825130304, C0DX.A03(652559621));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iAWi;
        int iA03 = C0DX.A03(-811439349);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.xiaomi.market.IMarketDownloadService");
                switch (i) {
                    case 1:
                        iAWi = API((Bundle) AnonymousClass002.A07(parcel, Bundle.CREATOR));
                        break;
                    case 2:
                        parcel.readString();
                        C0DX.A09(1416811659, C0DX.A03(1552795857));
                        iAWi = 0;
                        break;
                    case 3:
                        parcel.readString();
                        C0DX.A09(299937920, C0DX.A03(777418995));
                        iAWi = 0;
                        break;
                    case 4:
                        iAWi = ADw(parcel.readString());
                        break;
                    case 5:
                        iAWi = CmG(XiaomiDirectInstallAgentManager$2.A00(parcel.readStrongBinder()));
                        break;
                    case 6:
                        iAWi = DGI(XiaomiDirectInstallAgentManager$2.A00(parcel.readStrongBinder()));
                        break;
                    case 7:
                        iAWi = BW7();
                        break;
                    case 8:
                        iAWi = AWi();
                        break;
                }
                parcel2.writeNoException();
                parcel2.writeInt(iAWi);
                i3 = -887205629;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.xiaomi.market.IMarketDownloadService");
                i3 = 1982259187;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-1604836022, iA03);
        return zOnTransact;
    }

    public FakeXiaomiStoreDownloadService() {
        this(0);
        int iA03 = C0DX.A03(303336049);
        this.A02 = new P2D(this);
        C0DX.A09(698200755, iA03);
    }
}
