package com.facebook.profilo.ipc;

import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes.dex */
public final class IProfiloMultiProcessTraceService$Stub$Proxy implements IProfiloMultiProcessTraceService {
    public IBinder A00;

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceService
    public void Cam(long j, int i) {
        int iA03 = C0DX.A03(1767577486);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
            parcelObtain.writeLong(j);
            parcelObtain.writeInt(i);
            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1889979029, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(578514478, iA03);
            throw th;
        }
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceService
    public void CmP(IProfiloMultiProcessTraceListener iProfiloMultiProcessTraceListener) {
        int iA03 = C0DX.A03(-876090529);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
            parcelObtain.writeStrongInterface(iProfiloMultiProcessTraceListener);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-394959360, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1200062581, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-1467117008);
        IBinder iBinder = this.A00;
        C0DX.A09(463775479, iA03);
        return iBinder;
    }
}
