package com.facebook.fbservice.service;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import p000X.C0DX;

/* loaded from: classes2.dex */
public final class IBlueService$Stub$Proxy implements IBlueService {
    public IBinder A00;

    public static void A00(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    @Override // com.facebook.fbservice.service.IBlueService
    public boolean ADw(String str) {
        int iA03 = C0DX.A03(89602169);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.IBlueService");
            parcelObtain.writeString(str);
            this.A00.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1529107531, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1608345885, iA03);
            throw th;
        }
    }

    @Override // com.facebook.fbservice.service.IBlueService
    public boolean AEZ(RequestPriority requestPriority, String str) {
        int iA03 = C0DX.A03(-2026143436);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.IBlueService");
            parcelObtain.writeString(str);
            A00(parcelObtain, requestPriority);
            this.A00.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1904554486, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1457264975, iA03);
            throw th;
        }
    }

    @Override // com.facebook.fbservice.service.IBlueService
    public boolean CmD(ICompletionHandler iCompletionHandler, String str) {
        int iA03 = C0DX.A03(-1616644568);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.IBlueService");
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(iCompletionHandler);
            this.A00.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1139903088, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1225561177, iA03);
            throw th;
        }
    }

    @Override // com.facebook.fbservice.service.IBlueService
    public String DCV(Bundle bundle, ViewerContext viewerContext, CallerContext callerContext, String str, boolean z) {
        int iA03 = C0DX.A03(-923359697);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.IBlueService");
            parcelObtain.writeString(str);
            A00(parcelObtain, bundle);
            parcelObtain.writeInt(z ? 1 : 0);
            A00(parcelObtain, callerContext);
            A00(parcelObtain, viewerContext);
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(2051321409, iA03);
            return string;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-591938752, iA03);
            throw th;
        }
    }

    @Override // com.facebook.fbservice.service.IBlueService
    public String DCW(Bundle bundle, ViewerContext viewerContext, CallerContext callerContext, ICompletionHandler iCompletionHandler, String str, boolean z, boolean z2) {
        int iA03 = C0DX.A03(1099410229);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.IBlueService");
            parcelObtain.writeString(str);
            A00(parcelObtain, bundle);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(z2 ? 1 : 0);
            parcelObtain.writeStrongInterface(iCompletionHandler);
            A00(parcelObtain, callerContext);
            A00(parcelObtain, viewerContext);
            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(973686359, iA03);
            return string;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(2136977699, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1307174292);
        IBinder iBinder = this.A00;
        C0DX.A09(-1307656054, iA03);
        return iBinder;
    }
}
