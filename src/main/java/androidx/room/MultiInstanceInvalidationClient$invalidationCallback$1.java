package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42681u7;
import p000X.C0DX;
import p000X.C22389Akp;
import p000X.CXd;
import p000X.InterfaceC09350Kg;

/* loaded from: classes9.dex */
public final class MultiInstanceInvalidationClient$invalidationCallback$1 extends Binder implements IMultiInstanceInvalidationCallback {
    public final /* synthetic */ CXd A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiInstanceInvalidationClient$invalidationCallback$1(CXd cXd) {
        this();
        this.A00 = cXd;
        C0DX.A09(394481608, C0DX.A03(1098561548));
    }

    public static IMultiInstanceInvalidationCallback A00(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMultiInstanceInvalidationCallback.A00);
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationCallback)) {
            return (IMultiInstanceInvalidationCallback) iInterfaceQueryLocalInterface;
        }
        IMultiInstanceInvalidationCallback$Stub$Proxy iMultiInstanceInvalidationCallback$Stub$Proxy = new IMultiInstanceInvalidationCallback$Stub$Proxy();
        int iA03 = C0DX.A03(-34603265);
        iMultiInstanceInvalidationCallback$Stub$Proxy.A00 = iBinder;
        C0DX.A09(-1199259771, iA03);
        return iMultiInstanceInvalidationCallback$Stub$Proxy;
    }

    @Override // androidx.room.IMultiInstanceInvalidationCallback
    public void CA2(String[] strArr) {
        int iA0B = AbstractC36440HSv.A0B(strArr, 2086842990);
        CXd cXd = this.A00;
        AbstractC42681u7.A02(null, null, new C22389Akp(cXd, strArr, (InterfaceC09350Kg) null, 16, 42), cXd.A09, 3);
        C0DX.A09(675777619, iA0B);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(192379893, C0DX.A03(-1239158927));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-1846517339);
        String str = IMultiInstanceInvalidationCallback.A00;
        boolean zOnTransact = true;
        if (i < 1) {
            zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            i3 = 841729049;
        } else if (i <= 16777215) {
            parcel.enforceInterface(str);
            if (i == 1) {
                CA2(parcel.createStringArray());
                i3 = 1362070566;
            }
        } else if (i == 1598968902) {
            parcel2.writeString(str);
            i3 = -1123274343;
        }
        C0DX.A09(i3, iA03);
        return zOnTransact;
    }

    public MultiInstanceInvalidationClient$invalidationCallback$1() {
        int iA03 = C0DX.A03(-746530312);
        attachInterface(this, IMultiInstanceInvalidationCallback.A00);
        C0DX.A09(-538343544, iA03);
    }
}
