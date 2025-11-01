package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class IWorkManagerImpl$Stub$Proxy implements IWorkManagerImpl {
    public IBinder A00;

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void ARi(IWorkManagerImplCallback request, byte[] callback) {
        int iA03 = C0DX.A03(-1285316520);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IWorkManagerImpl.A00);
            parcelObtain.writeByteArray(callback);
            parcelObtain.writeStrongInterface(request);
            AbstractC44811L6q.A0v(this.A00, parcelObtain);
            parcelObtain.recycle();
            C0DX.A09(411634290, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-1583834266, iA03);
            throw th;
        }
    }

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void CzH(IWorkManagerImplCallback request, byte[] callback) {
        int iA03 = C0DX.A03(192426655);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IWorkManagerImpl.A00);
            parcelObtain.writeByteArray(callback);
            parcelObtain.writeStrongInterface(request);
            this.A00.transact(10, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(-114338685, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(1104218286, iA03);
            throw th;
        }
    }

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void D3c(IWorkManagerImplCallback request, byte[] callback) {
        int iA03 = C0DX.A03(-552939651);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IWorkManagerImpl.A00);
            parcelObtain.writeByteArray(callback);
            parcelObtain.writeStrongInterface(request);
            this.A00.transact(9, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(-2109272367, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(1991066056, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-1097495085);
        IBinder iBinder = this.A00;
        C0DX.A09(1129983574, iA03);
        return iBinder;
    }
}
