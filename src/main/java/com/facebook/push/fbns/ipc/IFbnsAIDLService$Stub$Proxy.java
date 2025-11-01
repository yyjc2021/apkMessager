package com.facebook.push.fbns.ipc;

import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes.dex */
public final class IFbnsAIDLService$Stub$Proxy implements IFbnsAIDLService {
    public IBinder A00;

    @Override // com.facebook.push.fbns.ipc.IFbnsAIDLService
    public FbnsAIDLResult CkL(FbnsAIDLRequest fbnsAIDLRequest) {
        int iA03 = C0DX.A03(1819998277);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.push.fbns.ipc.IFbnsAIDLService");
            parcelObtain.writeInt(1);
            fbnsAIDLRequest.writeToParcel(parcelObtain, 0);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            FbnsAIDLResult fbnsAIDLResult = (FbnsAIDLResult) (parcelObtain2.readInt() != 0 ? FbnsAIDLResult.CREATOR.createFromParcel(parcelObtain2) : null);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-413372834, iA03);
            return fbnsAIDLResult;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1651473098, iA03);
            throw th;
        }
    }

    @Override // com.facebook.push.fbns.ipc.IFbnsAIDLService
    public void DHP(FbnsAIDLRequest fbnsAIDLRequest) {
        int iA03 = C0DX.A03(1204005627);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.push.fbns.ipc.IFbnsAIDLService");
            parcelObtain.writeInt(1);
            fbnsAIDLRequest.writeToParcel(parcelObtain, 0);
            this.A00.transact(2, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(-1188527113, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(1041951890, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-335947478);
        IBinder iBinder = this.A00;
        C0DX.A09(-1666669739, iA03);
        return iBinder;
    }
}
