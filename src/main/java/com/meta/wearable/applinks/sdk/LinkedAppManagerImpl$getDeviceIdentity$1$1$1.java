package com.meta.wearable.applinks.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.wearable.applinks.AppLinkDeviceIdentityResponse;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC061004r;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50867Og2;
import p000X.AbstractC51209Omj;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C51134Oki;
import p000X.C51251OoY;
import p000X.Pg1;

/* loaded from: classes10.dex */
public final class LinkedAppManagerImpl$getDeviceIdentity$1$1$1 extends Binder implements IInterface {
    public final /* synthetic */ C51251OoY A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ Function2 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkedAppManagerImpl$getDeviceIdentity$1$1$1(C51251OoY c51251OoY, Function1 function1, Function2 function2) {
        this();
        this.A00 = c51251OoY;
        this.A02 = function2;
        this.A01 = function1;
        C0DX.A09(-342647989, C0DX.A03(1003156757));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-1763690653, C0DX.A03(64217025));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03;
        int i4;
        int iA032 = C0DX.A03(1551058542);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.wearable.applinks.IAppLinkDeviceIdentityResponseCallback");
                if (i == 2) {
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(AppLinkDeviceIdentityResponse.CREATOR);
                    iA03 = C0DX.A03(-1167155939);
                    C24750yX.A0G(arrayListCreateTypedArrayList, 0);
                    if (arrayListCreateTypedArrayList.isEmpty()) {
                        C18960nH.A0H("lam:LinkedAppManager", "getDeviceIdentity: onResult empty. Retry.", null);
                    }
                    AppLinkDeviceIdentityResponse appLinkDeviceIdentityResponse = (AppLinkDeviceIdentityResponse) AbstractC50864Ofz.A0w(arrayListCreateTypedArrayList);
                    byte[] bArr = appLinkDeviceIdentityResponse.serviceUUID;
                    C24750yX.A0B(bArr);
                    UUID uuidA0n = AbstractC50867Og2.A0n(bArr);
                    byte[] bArr2 = appLinkDeviceIdentityResponse.devicePublicKey;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("serviceUUID=");
                    sbA0k.append(uuidA0n);
                    sbA0k.append(" devicePublicKey=");
                    C24750yX.A0F(bArr2);
                    AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0e(AbstractC061004r.A06(new C51134Oki(24), bArr2), sbA0k));
                    this.A02.invoke(uuidA0n, bArr2);
                    i4 = 556967312;
                } else if (i == 3) {
                    int i5 = parcel.readInt();
                    String string = parcel.readString();
                    iA03 = C0DX.A03(957716623);
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("getDeviceIdentity: onError ");
                    sbA0k2.append(i5);
                    sbA0k2.append(". ");
                    sbA0k2.append(string);
                    AbstractC50864Ofz.A1Q(AnonymousClass001.A0g(sbA0k2, '.'));
                    Function1 function1 = this.A01;
                    Object objA0h = AbstractC93744aC.A0h(Pg1.A00, i5);
                    if (objA0h == null) {
                        objA0h = Pg1.A0A;
                    }
                    function1.invoke(objA0h);
                    i4 = -1258162753;
                }
                C0DX.A09(i4, iA03);
                i3 = 1530909779;
                C0DX.A09(i3, iA032);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.facebook.wearable.applinks.IAppLinkDeviceIdentityResponseCallback");
                i3 = 1272580860;
                C0DX.A09(i3, iA032);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-839780294, iA032);
        return zOnTransact;
    }

    public LinkedAppManagerImpl$getDeviceIdentity$1$1$1() {
        int iA03 = C0DX.A03(1233202031);
        attachInterface(this, "com.facebook.wearable.applinks.IAppLinkDeviceIdentityResponseCallback");
        C0DX.A09(449368144, iA03);
    }
}
