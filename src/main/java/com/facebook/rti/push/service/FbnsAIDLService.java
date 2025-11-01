package com.facebook.rti.push.service;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.push.fbns.ipc.FbnsAIDLRequest;
import com.facebook.push.fbns.ipc.FbnsAIDLResult;
import com.facebook.push.fbns.ipc.IFbnsAIDLService;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0QB;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.InterfaceC264315c;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class FbnsAIDLService extends Binder implements IFbnsAIDLService {
    public Context A00;
    public Map A01;

    public FbnsAIDLService() {
        int iA03 = C0DX.A03(-986241021);
        attachInterface(this, "com.facebook.push.fbns.ipc.IFbnsAIDLService");
        C0DX.A09(-1802141584, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private InterfaceC264315c A00(FbnsAIDLRequest fbnsAIDLRequest, boolean z) {
        IllegalArgumentException illegalArgumentExceptionA0L;
        int i;
        int i2;
        int iA03 = C0DX.A03(1757836597);
        if (fbnsAIDLRequest == null || (i2 = fbnsAIDLRequest.A00) < 0) {
            C18960nH.A0E("FbnsAIDLService", "Invalid FbnsAIDLRequest");
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("FbnsService received invalid FbnsAIDLRequest");
            i = 47240374;
        } else {
            C0QB c0qb = (C0QB) C0QB.A00.get(Integer.valueOf(i2));
            if (c0qb == null) {
                c0qb = C0QB.NOT_EXIST;
            }
            if (c0qb == C0QB.NOT_EXIST) {
                illegalArgumentExceptionA0L = AnonymousClass001.A0L("FbnsService operation not found");
                i = -783403537;
            } else if (c0qb.mHasReturn == z) {
                InterfaceC264315c interfaceC264315c = (InterfaceC264315c) this.A01.get(c0qb);
                if (interfaceC264315c != null) {
                    C0DX.A09(143105443, iA03);
                    return interfaceC264315c;
                }
                illegalArgumentExceptionA0L = AnonymousClass002.A05(c0qb, "FbnsService does not implement operation ", AnonymousClass001.A0k());
                i = 1761423386;
            } else {
                C18960nH.A0E("FbnsAIDLService", "FbnsAIDLOperation incorrect return type");
                illegalArgumentExceptionA0L = AnonymousClass001.A0L("FbnsService operation incorrect return type");
                i = -2746196;
            }
        }
        C0DX.A09(i, iA03);
        throw illegalArgumentExceptionA0L;
    }

    @Override // com.facebook.push.fbns.ipc.IFbnsAIDLService
    public FbnsAIDLResult CkL(FbnsAIDLRequest fbnsAIDLRequest) {
        int iA03 = C0DX.A03(91810972);
        InterfaceC264315c interfaceC264315cA00 = A00(fbnsAIDLRequest, true);
        Context context = this.A00;
        Bundle bundle = ((FbnsAIDLResult) fbnsAIDLRequest).A00;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
        }
        FbnsAIDLResult fbnsAIDLResult = new FbnsAIDLResult(interfaceC264315cA00.AP9(context, bundle));
        C0DX.A09(576271924, iA03);
        return fbnsAIDLResult;
    }

    @Override // com.facebook.push.fbns.ipc.IFbnsAIDLService
    public void DHP(FbnsAIDLRequest fbnsAIDLRequest) {
        int iA03 = C0DX.A03(812821291);
        InterfaceC264315c interfaceC264315cA00 = A00(fbnsAIDLRequest, false);
        Context context = this.A00;
        Bundle bundle = ((FbnsAIDLResult) fbnsAIDLRequest).A00;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
        }
        interfaceC264315cA00.APD(context, bundle);
        C0DX.A09(283333045, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(920453875, C0DX.A03(1307666724));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-761289823);
        boolean zOnTransact = true;
        if (i < 1) {
            zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            i3 = -925902130;
        } else if (i <= 16777215) {
            parcel.enforceInterface("com.facebook.push.fbns.ipc.IFbnsAIDLService");
            if (i != 1) {
                if (i == 2) {
                    DHP((FbnsAIDLRequest) AnonymousClass002.A07(parcel, FbnsAIDLRequest.CREATOR));
                }
                zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                i3 = -925902130;
            } else {
                FbnsAIDLResult fbnsAIDLResultCkL = CkL((FbnsAIDLRequest) AnonymousClass002.A07(parcel, FbnsAIDLRequest.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(1);
                fbnsAIDLResultCkL.writeToParcel(parcel2, 1);
            }
            i3 = 987443338;
        } else if (i == 1598968902) {
            parcel2.writeString("com.facebook.push.fbns.ipc.IFbnsAIDLService");
            i3 = -1081379517;
        }
        C0DX.A09(i3, iA03);
        return zOnTransact;
    }
}
