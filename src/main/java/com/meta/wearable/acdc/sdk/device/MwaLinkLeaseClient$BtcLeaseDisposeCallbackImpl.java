package com.meta.wearable.acdc.sdk.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.meta.wearable.acdc.BtcDisposeLeaseResponseFailure;
import com.meta.wearable.acdc.BtcDisposeLeaseResponseSuccess;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C39705ItX;
import p000X.EnumC39930IxD;
import p000X.J67;

/* loaded from: classes8.dex */
public final class MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl extends Binder implements IInterface {
    public final Function1 A00;
    public final /* synthetic */ J67 A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl(J67 j67, Function1 function1) {
        this();
        this.A01 = j67;
        int iA03 = C0DX.A03(-486958909);
        this.A00 = function1;
        C0DX.A09(-236940657, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(720093200, C0DX.A03(48654112));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(1285901199);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.BtcDisposeLeaseResponseCallback");
                if (i == 2) {
                    Parcelable.Creator creator = BtcDisposeLeaseResponseSuccess.CREATOR;
                    if (parcel.readInt() != 0) {
                        creator.createFromParcel(parcel);
                    }
                    int iA032 = C0DX.A03(2073155933);
                    synchronized (this.A01.A03) {
                        try {
                            AbstractC42006Jte.A04(this.A00, C0Es.A00);
                        } catch (Throwable th) {
                            C0DX.A09(-1877725046, iA032);
                            throw th;
                        }
                    }
                    C0DX.A09(73303302, iA032);
                } else if (i == 3) {
                    BtcDisposeLeaseResponseFailure btcDisposeLeaseResponseFailure = (BtcDisposeLeaseResponseFailure) AnonymousClass002.A07(parcel, BtcDisposeLeaseResponseFailure.CREATOR);
                    int iA0B = AbstractC36440HSv.A0B(btcDisposeLeaseResponseFailure, -159389578);
                    C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(btcDisposeLeaseResponseFailure.error, "failure: MWA BTC lease dispose failed with error ", ": ", btcDisposeLeaseResponseFailure.message));
                    EnumC39930IxD enumC39930IxD = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, btcDisposeLeaseResponseFailure.error);
                    if (enumC39930IxD == null) {
                        enumC39930IxD = EnumC39930IxD.A0B;
                    }
                    AbstractC42006Jte.A05(this.A00, enumC39930IxD);
                    C0DX.A09(376647128, iA0B);
                }
                i3 = -1706910549;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.BtcDisposeLeaseResponseCallback");
                i3 = 1316674580;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(726827779, iA03);
        return zOnTransact;
    }

    public MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl() {
        int iA03 = C0DX.A03(-1111355510);
        attachInterface(this, "com.meta.wearable.acdc.BtcDisposeLeaseResponseCallback");
        C0DX.A09(-786105642, iA03);
    }
}
