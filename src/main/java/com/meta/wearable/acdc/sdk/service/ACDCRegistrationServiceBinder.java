package com.meta.wearable.acdc.sdk.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.wearable.acdc.sdk.ACDCRegistrationCallback;
import com.meta.wearable.acdc.sdk.ACDCRegistrationCallback$Stub$Proxy;
import com.meta.wearable.acdc.sdk.ACDCRegistrationRequest;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback$Stub$Proxy;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationRequest;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.C43773Kkv;
import p000X.InterfaceC44499Kxg;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ACDCRegistrationServiceBinder extends Binder implements IInterface {
    public InterfaceC44499Kxg A00;
    public Object A01;
    public Object A02;
    public boolean A03;
    public boolean A04;

    public ACDCRegistrationServiceBinder() {
        int iA03 = C0DX.A03(1843003788);
        attachInterface(this, "com.meta.wearable.acdc.sdk.ACDCRegistrationService");
        C0DX.A09(-1554964010, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ACDCRegistrationCallback A00(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.meta.wearable.acdc.sdk.ACDCRegistrationCallback");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ACDCRegistrationCallback)) {
            return (ACDCRegistrationCallback) iInterfaceQueryLocalInterface;
        }
        ACDCRegistrationCallback$Stub$Proxy aCDCRegistrationCallback$Stub$Proxy = new ACDCRegistrationCallback$Stub$Proxy();
        int iA03 = C0DX.A03(710377062);
        aCDCRegistrationCallback$Stub$Proxy.A00 = iBinder;
        C0DX.A09(1357082999, iA03);
        return aCDCRegistrationCallback$Stub$Proxy;
    }

    public static ACDCUnregistrationCallback A01(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ACDCUnregistrationCallback)) {
            return (ACDCUnregistrationCallback) iInterfaceQueryLocalInterface;
        }
        ACDCUnregistrationCallback$Stub$Proxy aCDCUnregistrationCallback$Stub$Proxy = new ACDCUnregistrationCallback$Stub$Proxy();
        int iA03 = C0DX.A03(-1763438418);
        aCDCUnregistrationCallback$Stub$Proxy.A00 = iBinder;
        C0DX.A09(-432484447, iA03);
        return aCDCUnregistrationCallback$Stub$Proxy;
    }

    private final void A02(ACDCRegistrationCallback aCDCRegistrationCallback, String str) {
        int iA03 = C0DX.A03(1691416376);
        C39705ItX.A00.mo3i("ACDCRegistrationServiceBinder", str);
        this.A00.CmO(new C43773Kkv(str, aCDCRegistrationCallback, 7));
        C0DX.A09(697646909, iA03);
    }

    private final void A03(ACDCUnregistrationCallback aCDCUnregistrationCallback, String str) {
        int iA03 = C0DX.A03(114079657);
        C39705ItX.A00.mo3i("ACDCRegistrationServiceBinder", str);
        this.A00.DGx(new C43773Kkv(str, aCDCUnregistrationCallback, 10));
        C0DX.A09(-1988464092, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-375078128, C0DX.A03(-1038925143));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws Throwable {
        int i3;
        int iA0B;
        int i4;
        int i5;
        int iA03 = C0DX.A03(1274064471);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.sdk.ACDCRegistrationService");
                if (i == 2) {
                    ACDCRegistrationCallback aCDCRegistrationCallbackA00 = A00(parcel.readStrongBinder());
                    iA0B = AbstractC36440HSv.A0B(aCDCRegistrationCallbackA00, -2016620046);
                    synchronized (this.A01) {
                        try {
                            if (!this.A03) {
                                A02(aCDCRegistrationCallbackA00, "startRegistration");
                            }
                        } catch (Throwable th) {
                            th = th;
                            i4 = 596576368;
                            C0DX.A09(i4, iA0B);
                            throw th;
                        }
                    }
                    i5 = -59823951;
                    C0DX.A09(i5, iA0B);
                    parcel2.writeNoException();
                    i3 = 118811525;
                } else if (i == 3) {
                    ACDCUnregistrationCallback aCDCUnregistrationCallbackA01 = A01(parcel.readStrongBinder());
                    iA0B = AbstractC36440HSv.A0B(aCDCUnregistrationCallbackA01, -1474040278);
                    synchronized (this.A02) {
                        try {
                            if (!this.A04) {
                                A03(aCDCUnregistrationCallbackA01, "startUnregistration");
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i4 = 974845645;
                            C0DX.A09(i4, iA0B);
                            throw th;
                        }
                    }
                    i5 = -125432494;
                    C0DX.A09(i5, iA0B);
                    parcel2.writeNoException();
                    i3 = 118811525;
                } else if (i == 4) {
                    Parcelable.Creator creator = ACDCRegistrationRequest.CREATOR;
                    if (parcel.readInt() != 0) {
                        creator.createFromParcel(parcel);
                    }
                    ACDCRegistrationCallback aCDCRegistrationCallbackA002 = A00(parcel.readStrongBinder());
                    iA0B = C0DX.A03(-59514676);
                    C24750yX.A0G(aCDCRegistrationCallbackA002, 1);
                    synchronized (this.A01) {
                        try {
                            this.A03 = true;
                            A02(aCDCRegistrationCallbackA002, "startRegistrationV2");
                        } catch (Throwable th3) {
                            th = th3;
                            i4 = 471568930;
                            C0DX.A09(i4, iA0B);
                            throw th;
                        }
                    }
                    i5 = 1088816205;
                    C0DX.A09(i5, iA0B);
                    parcel2.writeNoException();
                    i3 = 118811525;
                } else if (i == 5) {
                    Object objA07 = AnonymousClass002.A07(parcel, ACDCUnregistrationRequest.CREATOR);
                    ACDCUnregistrationCallback aCDCUnregistrationCallbackA012 = A01(parcel.readStrongBinder());
                    iA0B = C0DX.A03(880741515);
                    AbstractC93754aD.A1N(objA07, aCDCUnregistrationCallbackA012, 1);
                    synchronized (this.A02) {
                        try {
                            this.A04 = true;
                            A03(aCDCUnregistrationCallbackA012, "startUnregistrationV2");
                        } catch (Throwable th4) {
                            th = th4;
                            i4 = -1044316196;
                            C0DX.A09(i4, iA0B);
                            throw th;
                        }
                    }
                    i5 = -566797391;
                    C0DX.A09(i5, iA0B);
                    parcel2.writeNoException();
                    i3 = 118811525;
                }
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.sdk.ACDCRegistrationService");
                i3 = 1892269846;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(2090658476, iA03);
        return zOnTransact;
    }
}
