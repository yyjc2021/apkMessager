package com.sec.android.app.samsungapps.downloadservice.aidl;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;

/* loaded from: classes10.dex */
public final class IGalaxyStoreDownloadCallback$Stub$Proxy implements IGalaxyStoreDownloadCallback {
    public IBinder A00;

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    public void C3N(String str, int i) {
        int iA03 = C0DX.A03(1262266218);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            this.A00.transact(2, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(1958353276, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(1793551453, iA03);
            throw th;
        }
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    public void CN1(String str, float f, long j) {
        int iA03 = C0DX.A03(-1116893604);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(100L);
            parcelObtain.writeFloat(f);
            this.A00.transact(3, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(1385210236, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(609468397, iA03);
            throw th;
        }
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    public void CWF(String str, int i, String str2) {
        int iA03 = C0DX.A03(1513386760);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str2);
            AbstractC44811L6q.A0v(this.A00, parcelObtain);
            parcelObtain.recycle();
            C0DX.A09(-247607057, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-103999645, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-1284916534);
        IBinder iBinder = this.A00;
        C0DX.A09(-1826486074, iA03);
        return iBinder;
    }
}
