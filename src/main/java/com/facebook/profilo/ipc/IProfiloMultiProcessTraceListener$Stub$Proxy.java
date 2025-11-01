package com.facebook.profilo.ipc;

import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes.dex */
public final class IProfiloMultiProcessTraceListener$Stub$Proxy implements IProfiloMultiProcessTraceListener {
    public IBinder A00;

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void COA(IProfiloMultiProcessTraceService iProfiloMultiProcessTraceService) {
        int iA03 = C0DX.A03(1362976392);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
            parcelObtain.writeStrongInterface(iProfiloMultiProcessTraceService);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1909349038, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-696220556, iA03);
            throw th;
        }
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void DLG(long j) {
        int iA03 = C0DX.A03(998603740);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
            parcelObtain.writeLong(j);
            this.A00.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(487985078, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-187866108, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-257488506);
        IBinder iBinder = this.A00;
        C0DX.A09(110362939, iA03);
        return iBinder;
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceAbort(TraceContext traceContext) {
        int iA03 = C0DX.A03(1986484698);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
            parcelObtain.writeInt(1);
            traceContext.writeToParcel(parcelObtain, 0);
            this.A00.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-179953565, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1267779512, iA03);
            throw th;
        }
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceStart(TraceContext traceContext) {
        int iA03 = C0DX.A03(-1597150464);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
            parcelObtain.writeInt(1);
            traceContext.writeToParcel(parcelObtain, 0);
            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-167354463, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1368883312, iA03);
            throw th;
        }
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceStop(TraceContext traceContext) {
        int iA03 = C0DX.A03(-1403041515);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
            parcelObtain.writeInt(1);
            traceContext.writeToParcel(parcelObtain, 0);
            this.A00.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1812920640, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(219451110, iA03);
            throw th;
        }
    }
}
