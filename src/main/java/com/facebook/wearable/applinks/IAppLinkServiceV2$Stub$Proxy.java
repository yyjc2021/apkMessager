package com.facebook.wearable.applinks;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes10.dex */
public final class IAppLinkServiceV2$Stub$Proxy implements IInterface {
    public IBinder A00;

    public void A00(AppLinkLinkInfoRequest appLinkLinkInfoRequest, IAppLinkLinkInfoResponseCallback iAppLinkLinkInfoResponseCallback) {
        int iA03 = C0DX.A03(-707953240);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.wearable.applinks.IAppLinkServiceV2");
            if (appLinkLinkInfoRequest != null) {
                parcelObtain.writeInt(1);
                appLinkLinkInfoRequest.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongInterface(iAppLinkLinkInfoResponseCallback);
            this.A00.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1121561150, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(381500791, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1001308424);
        IBinder iBinder = this.A00;
        C0DX.A09(2078826187, iA03);
        return iBinder;
    }
}
