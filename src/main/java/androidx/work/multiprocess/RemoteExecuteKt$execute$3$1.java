package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0DX;
import p000X.InterfaceC09350Kg;

/* loaded from: classes9.dex */
public final class RemoteExecuteKt$execute$3$1 extends Binder implements IWorkManagerImplCallback {
    public final /* synthetic */ InterfaceC09350Kg A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemoteExecuteKt$execute$3$1(InterfaceC09350Kg interfaceC09350Kg) {
        this();
        this.A00 = interfaceC09350Kg;
        C0DX.A09(-163296597, C0DX.A03(2124878144));
    }

    public static IWorkManagerImplCallback A00(IBinder obj) {
        if (obj == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IWorkManagerImplCallback.A00);
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IWorkManagerImplCallback)) {
            return (IWorkManagerImplCallback) iInterfaceQueryLocalInterface;
        }
        IWorkManagerImplCallback$Stub$Proxy iWorkManagerImplCallback$Stub$Proxy = new IWorkManagerImplCallback$Stub$Proxy();
        int iA03 = C0DX.A03(-666504642);
        iWorkManagerImplCallback$Stub$Proxy.A00 = obj;
        C0DX.A09(1042408621, iA03);
        return iWorkManagerImplCallback$Stub$Proxy;
    }

    public static IWorkManagerImplCallback A01(Parcel parcel) {
        return A00(parcel.readStrongBinder());
    }

    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
    public void C4b(String str) {
        int iA03 = C0DX.A03(209534565);
        this.A00.resumeWith(C0AX.A00(AnonymousClass001.A0T(str)));
        C0DX.A09(-450661061, iA03);
    }

    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
    public void CYF(byte[] bArr) {
        int iA0B = AbstractC36440HSv.A0B(bArr, 661768287);
        this.A00.resumeWith(bArr);
        C0DX.A09(-1310412515, iA0B);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1332910552, C0DX.A03(2145957569));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003b  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        int i;
        int iA03 = C0DX.A03(-1152981776);
        String str = IWorkManagerImplCallback.A00;
        boolean zOnTransact = true;
        if (code < 1) {
            zOnTransact = super.onTransact(code, data, reply, flags);
            i = 2119956713;
        } else if (code <= 16777215) {
            data.enforceInterface(str);
            if (code != 1) {
                if (code == 2) {
                    C4b(data.readString());
                }
                zOnTransact = super.onTransact(code, data, reply, flags);
                i = 2119956713;
            } else {
                CYF(data.createByteArray());
            }
            i = -1027841409;
        } else if (code == 1598968902) {
            reply.writeString(str);
            i = 976685070;
        }
        C0DX.A09(i, iA03);
        return zOnTransact;
    }

    public RemoteExecuteKt$execute$3$1() {
        int iA03 = C0DX.A03(-1814143413);
        attachInterface(this, IWorkManagerImplCallback.A00);
        C0DX.A09(280964456, iA03);
    }
}
