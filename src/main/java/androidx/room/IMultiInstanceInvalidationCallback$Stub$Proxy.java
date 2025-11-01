package androidx.room;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class IMultiInstanceInvalidationCallback$Stub$Proxy implements IMultiInstanceInvalidationCallback {
    public IBinder A00;

    @Override // androidx.room.IMultiInstanceInvalidationCallback
    public void CA2(String[] strArr) {
        int iA03 = C0DX.A03(1388715494);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMultiInstanceInvalidationCallback.A00);
            parcelObtain.writeStringArray(strArr);
            AbstractC44811L6q.A0v(this.A00, parcelObtain);
            parcelObtain.recycle();
            C0DX.A09(1465223271, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-1710716750, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(2045860165);
        IBinder iBinder = this.A00;
        C0DX.A09(-127376064, iA03);
        return iBinder;
    }
}
