package com.sec.android.app.samsungapps.downloadservice.aidl;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes10.dex */
public final class IGalaxyStoreDownloadService$Stub$Proxy implements IGalaxyStoreDownloadService {
    public IBinder A00;

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void AE3(String str) {
        int iA03 = C0DX.A03(1126411774);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
            parcelObtain.writeString(str);
            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1821696996, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-380424201, iA03);
            throw th;
        }
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void APK(Bundle bundle, IGalaxyStoreDownloadCallback iGalaxyStoreDownloadCallback) {
        int iA03 = C0DX.A03(-1433854231);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongInterface(iGalaxyStoreDownloadCallback);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(47907361, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-733732898, iA03);
            throw th;
        }
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService
    public void BSv(Bundle bundle) {
        int iA03 = C0DX.A03(-1804808989);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService");
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.A00.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1820646487, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1816901655, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(2113744178);
        IBinder iBinder = this.A00;
        C0DX.A09(1009501896, iA03);
        return iBinder;
    }
}
