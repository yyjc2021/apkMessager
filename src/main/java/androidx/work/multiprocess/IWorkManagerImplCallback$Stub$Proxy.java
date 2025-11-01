package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class IWorkManagerImplCallback$Stub$Proxy implements IWorkManagerImplCallback {
    public IBinder A00;

    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
    public void C4b(String error) {
        int iA03 = C0DX.A03(-789005235);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IWorkManagerImplCallback.A00);
            parcelObtain.writeString(error);
            this.A00.transact(2, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(110525406, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(752696391, iA03);
            throw th;
        }
    }

    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
    public void CYF(byte[] response) {
        int iA03 = C0DX.A03(-244052650);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IWorkManagerImplCallback.A00);
            parcelObtain.writeByteArray(response);
            AbstractC44811L6q.A0v(this.A00, parcelObtain);
            parcelObtain.recycle();
            C0DX.A09(1542082147, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(763151382, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-947407510);
        IBinder iBinder = this.A00;
        C0DX.A09(-2047923711, iA03);
        return iBinder;
    }
}
