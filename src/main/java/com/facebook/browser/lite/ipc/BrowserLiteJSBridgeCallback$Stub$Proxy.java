package com.facebook.browser.lite.ipc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class BrowserLiteJSBridgeCallback$Stub$Proxy implements BrowserLiteJSBridgeCallback {
    public IBinder A00;

    @Override // com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback
    public void BsY(Bundle bundle, BrowserLiteJSBridgeCall browserLiteJSBridgeCall, int i) {
        int iA03 = C0DX.A03(325235748);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback");
            parcelObtain.writeInt(1);
            browserLiteJSBridgeCall.writeToParcel(parcelObtain, 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1650597332, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(115605958, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-1923025637);
        IBinder iBinder = this.A00;
        C0DX.A09(-541048375, iA03);
        return iBinder;
    }
}
