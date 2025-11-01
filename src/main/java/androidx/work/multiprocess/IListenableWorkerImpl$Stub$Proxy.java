package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C0RU;

/* loaded from: classes9.dex */
public final class IListenableWorkerImpl$Stub$Proxy implements IListenableWorkerImpl {
    public IBinder A00;

    @Override // androidx.work.multiprocess.IListenableWorkerImpl
    public void ApQ() {
        throw C0RU.createAndThrow();
    }

    @Override // androidx.work.multiprocess.IListenableWorkerImpl
    public void BUT(IWorkManagerImplCallback request, byte[] callback) {
        int iA03 = C0DX.A03(543651921);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IListenableWorkerImpl.A00);
            parcelObtain.writeByteArray(callback);
            parcelObtain.writeStrongInterface(request);
            this.A00.transact(2, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(-583805937, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-984696325, iA03);
            throw th;
        }
    }

    @Override // androidx.work.multiprocess.IListenableWorkerImpl
    public void DD2(IWorkManagerImplCallback request, byte[] callback) {
        int iA03 = C0DX.A03(427052451);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IListenableWorkerImpl.A00);
            parcelObtain.writeByteArray(callback);
            parcelObtain.writeStrongInterface(request);
            AbstractC44811L6q.A0v(this.A00, parcelObtain);
            parcelObtain.recycle();
            C0DX.A09(951945071, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-1028988993, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(189364128);
        IBinder iBinder = this.A00;
        C0DX.A09(166295197, iA03);
        return iBinder;
    }
}
