package com.facebook.neko.directinstall.installer;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback$Stub$Proxy;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService;
import p000X.AbstractC52805Pth;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.P2C;

/* loaded from: classes10.dex */
public final class FakeGalaxyStoreDownloadService extends Binder implements IGalaxyStoreDownloadService {
    public IGalaxyStoreDownloadCallback A00;
    public String A01;
    public final AbstractC52805Pth A02;

    public FakeGalaxyStoreDownloadService(int i) {
        int iA03 = C0DX.A03(-76534373);
        attachInterface(this, "com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
        C0DX.A09(566013934, iA03);
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void AE3(String str) {
        int iA03 = C0DX.A03(-1829436563);
        int iA032 = C0DX.A03(1965328464);
        this.A01 = null;
        this.A00 = null;
        C0DX.A09(-1466418374, iA032);
        C0DX.A09(-222412958, iA03);
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void APK(Bundle bundle, IGalaxyStoreDownloadCallback iGalaxyStoreDownloadCallback) {
        int iA03 = C0DX.A03(-937945433);
        C24750yX.A0I(bundle, iGalaxyStoreDownloadCallback);
        this.A01 = bundle.getString("packageName");
        this.A00 = iGalaxyStoreDownloadCallback;
        this.A02.A00();
        C0DX.A09(1218973145, iA03);
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void BSv(Bundle bundle) {
        C0DX.A09(-1050939114, C0DX.A03(1014484981));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(911817834, C0DX.A03(1129977348));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        IGalaxyStoreDownloadCallback iGalaxyStoreDownloadCallback;
        int iA03 = C0DX.A03(-316135644);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
                if (i == 1) {
                    Bundle bundle = (Bundle) AnonymousClass002.A07(parcel, Bundle.CREATOR);
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder == null) {
                        iGalaxyStoreDownloadCallback = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGalaxyStoreDownloadCallback)) {
                            IGalaxyStoreDownloadCallback$Stub$Proxy iGalaxyStoreDownloadCallback$Stub$Proxy = new IGalaxyStoreDownloadCallback$Stub$Proxy();
                            int iA032 = C0DX.A03(486272370);
                            iGalaxyStoreDownloadCallback$Stub$Proxy.A00 = strongBinder;
                            C0DX.A09(606119398, iA032);
                            iGalaxyStoreDownloadCallback = iGalaxyStoreDownloadCallback$Stub$Proxy;
                        } else {
                            iGalaxyStoreDownloadCallback = (IGalaxyStoreDownloadCallback) iInterfaceQueryLocalInterface;
                        }
                    }
                    APK(bundle, iGalaxyStoreDownloadCallback);
                } else if (i == 2) {
                    AE3(parcel.readString());
                } else if (i == 3) {
                    BSv((Bundle) AnonymousClass002.A07(parcel, Bundle.CREATOR));
                }
                parcel2.writeNoException();
                i3 = -1060520117;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
                i3 = 1440508335;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(449848808, iA03);
        return zOnTransact;
    }

    public FakeGalaxyStoreDownloadService() {
        this(0);
        int iA03 = C0DX.A03(1270021089);
        this.A02 = new P2C(this);
        C0DX.A09(310584470, iA03);
    }
}
