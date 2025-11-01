package com.meta.wearable.acdc.sdk.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.meta.wearable.acdc.BtcLeaseResponseFailure;
import com.meta.wearable.acdc.BtcLeaseResponseSuccess;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C39705ItX;
import p000X.EnumC39930IxD;
import p000X.J67;

/* loaded from: classes8.dex */
public final class MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl extends Binder implements IInterface {
    public final Function1 A00;
    public final /* synthetic */ J67 A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl(J67 j67, Function1 function1) {
        this();
        this.A01 = j67;
        int iA03 = C0DX.A03(-1855543181);
        this.A00 = function1;
        C0DX.A09(1012836737, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1484952669, C0DX.A03(747958999));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(1382363005);
        boolean zOnTransact = true;
        if (i < 1) {
            zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            i3 = -1681345166;
        } else if (i <= 16777215) {
            parcel.enforceInterface("com.meta.wearable.acdc.BtcLeaseResponseCallback");
            if (i != 2) {
                if (i == 3) {
                    BtcLeaseResponseFailure btcLeaseResponseFailure = (BtcLeaseResponseFailure) AnonymousClass002.A07(parcel, BtcLeaseResponseFailure.CREATOR);
                    int iA0B = AbstractC36440HSv.A0B(btcLeaseResponseFailure, 349723560);
                    synchronized (this.A01.A03) {
                        try {
                            C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(btcLeaseResponseFailure.error, "failure: MWA BTC lease request failed with error ", ": ", btcLeaseResponseFailure.message));
                            EnumEntries enumEntries = EnumC39930IxD.A01;
                            EnumC39930IxD enumC39930IxD = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, btcLeaseResponseFailure.error);
                            if (enumC39930IxD == null) {
                                enumC39930IxD = EnumC39930IxD.A0B;
                            }
                            AbstractC42006Jte.A05(this.A00, enumC39930IxD);
                        } catch (Throwable th) {
                            C0DX.A09(1139201615, iA0B);
                            throw th;
                        }
                    }
                    C0DX.A09(-137088902, iA0B);
                }
                zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                i3 = -1681345166;
            } else {
                Object objA07 = AnonymousClass002.A07(parcel, BtcLeaseResponseSuccess.CREATOR);
                int iA0B2 = AbstractC36440HSv.A0B(objA07, -815941033);
                synchronized (this.A01.A03) {
                    try {
                        AbstractC42006Jte.A04(this.A00, objA07);
                    } catch (Throwable th2) {
                        C0DX.A09(-150655523, iA0B2);
                        throw th2;
                    }
                }
                C0DX.A09(-653972251, iA0B2);
            }
            i3 = 1812006977;
        } else if (i == 1598968902) {
            parcel2.writeString("com.meta.wearable.acdc.BtcLeaseResponseCallback");
            i3 = -1776210192;
        }
        C0DX.A09(i3, iA03);
        return zOnTransact;
    }

    public MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl() {
        int iA03 = C0DX.A03(1693305837);
        attachInterface(this, "com.meta.wearable.acdc.BtcLeaseResponseCallback");
        C0DX.A09(1532709603, iA03);
    }
}
