package androidx.room;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class IMultiInstanceInvalidationService$Stub$Proxy implements IMultiInstanceInvalidationService {
    public IBinder A00;

    @Override // androidx.room.IMultiInstanceInvalidationService
    public void ACL(int i, String[] strArr) {
        int iA03 = C0DX.A03(374409898);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMultiInstanceInvalidationService.A00);
            parcelObtain.writeInt(i);
            parcelObtain.writeStringArray(strArr);
            this.A00.transact(3, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(432133994, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-1467889831, iA03);
            throw th;
        }
    }

    @Override // androidx.room.IMultiInstanceInvalidationService
    public int CmA(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
        int iA03 = C0DX.A03(1000645558);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMultiInstanceInvalidationService.A00);
            parcelObtain.writeStrongInterface(iMultiInstanceInvalidationCallback);
            parcelObtain.writeString(str);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 1);
            int i = parcelObtain2.readInt();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(80018755, iA03);
            return i;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1304019163, iA03);
            throw th;
        }
    }

    @Override // androidx.room.IMultiInstanceInvalidationService
    public void DGp(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i) {
        int iA03 = C0DX.A03(1925178080);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMultiInstanceInvalidationService.A00);
            parcelObtain.writeStrongInterface(iMultiInstanceInvalidationCallback);
            parcelObtain.writeInt(i);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 2);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(265624576, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(32360644, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(345366624);
        IBinder iBinder = this.A00;
        C0DX.A09(-384660932, iA03);
        return iBinder;
    }
}
