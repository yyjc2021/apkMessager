package com.xiaomi.market;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes11.dex */
public final class IDownloadCallback$Stub$Proxy implements IDownloadCallback {
    public IBinder A00;

    @Override // com.xiaomi.market.IDownloadCallback
    public void C3O(String str, int i, String str2) {
        int iA03 = C0DX.A03(-2107269528);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str2);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 2);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(844029172, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1818176817, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IDownloadCallback
    public void CN2(String str, float f) {
        int iA03 = C0DX.A03(-564295723);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(100L);
            parcelObtain.writeFloat(f);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 3);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(755066518, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-259536704, iA03);
            throw th;
        }
    }

    @Override // com.xiaomi.market.IDownloadCallback
    public void CWF(String str, int i, String str2) {
        int iA03 = C0DX.A03(98528078);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.market.IDownloadCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str2);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 1);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-755031180, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-865783883, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1509759323);
        IBinder iBinder = this.A00;
        C0DX.A09(1713897700, iA03);
        return iBinder;
    }
}
