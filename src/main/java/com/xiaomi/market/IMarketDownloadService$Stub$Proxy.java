package com.xiaomi.market;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes10.dex */
public final class IMarketDownloadService$Stub$Proxy implements IMarketDownloadService {
    public IBinder A00;

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean ADw(String str) {
        int iA03 = C0DX.A03(-2022353659);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            parcelObtain.writeString(str);
            this.A00.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-2000903893, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-2095468727, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean API(Bundle bundle) {
        int iA03 = C0DX.A03(-495027169);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(624091011, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(111992093, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public int AWi() {
        int iA03 = C0DX.A03(-157122105);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            this.A00.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            int i = parcelObtain2.readInt();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(139172040, iA03);
            return i;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1927447758, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean BW7() {
        int iA03 = C0DX.A03(-1772007582);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            this.A00.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1032744999, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-162752194, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean CmG(IDownloadCallback iDownloadCallback) {
        int iA03 = C0DX.A03(-1603349227);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            parcelObtain.writeStrongInterface(iDownloadCallback);
            this.A00.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-794460711, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(2119061890, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IMarketDownloadService
    public boolean DGI(IDownloadCallback iDownloadCallback) {
        int iA03 = C0DX.A03(-78849943);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IMarketDownloadService");
            parcelObtain.writeStrongInterface(iDownloadCallback);
            this.A00.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(547446441, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(499832632, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1508016265);
        IBinder iBinder = this.A00;
        C0DX.A09(377503589, iA03);
        return iBinder;
    }
}
