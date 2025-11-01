package com.meta.wearable.acdc.sdk.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.meta.wearable.acdc.WiFiLeaseDisposeResponseFailure;
import com.meta.wearable.acdc.WiFiLeaseDisposeResponseSuccess;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.EnumC39930IxD;
import p000X.J67;

/* loaded from: classes8.dex */
public final class MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl extends Binder implements IInterface {
    public final AtomicBoolean A00;
    public final Function1 A01;
    public final /* synthetic */ J67 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl(J67 j67, Function1 function1) {
        this();
        this.A02 = j67;
        int iA03 = C0DX.A03(-268820316);
        this.A01 = function1;
        this.A00 = AbstractC93744aC.A10();
        C0DX.A09(-1932124236, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(262415438, C0DX.A03(-1351341770));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03;
        int i4;
        int iA032;
        int i5;
        int iA033 = C0DX.A03(392090931);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.WiFiLeaseDisposeCallback");
                if (i == 2) {
                    iA03 = C0DX.A03(899653598);
                    if (!this.A00.getAndSet(true)) {
                        synchronized (this.A02.A03) {
                            try {
                                AbstractC42006Jte.A04(this.A01, C0Es.A00);
                            } catch (Throwable th) {
                                C0DX.A09(-1328151577, iA03);
                                throw th;
                            }
                        }
                    }
                    i4 = -874703330;
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            Parcelable.Creator creator = WiFiLeaseDisposeResponseSuccess.CREATOR;
                            if (parcel.readInt() != 0) {
                                creator.createFromParcel(parcel);
                            }
                            iA032 = C0DX.A03(-1364841743);
                            if (!this.A00.getAndSet(true)) {
                                synchronized (this.A02.A03) {
                                    try {
                                        AbstractC42006Jte.A04(this.A01, C0Es.A00);
                                    } catch (Throwable th2) {
                                        C0DX.A09(1568747843, iA032);
                                        throw th2;
                                    }
                                }
                            }
                            i5 = 2122566229;
                        } else if (i == 5) {
                            WiFiLeaseDisposeResponseFailure wiFiLeaseDisposeResponseFailure = (WiFiLeaseDisposeResponseFailure) AnonymousClass002.A07(parcel, WiFiLeaseDisposeResponseFailure.CREATOR);
                            iA032 = AbstractC36440HSv.A0B(wiFiLeaseDisposeResponseFailure, -26968461);
                            if (!this.A00.getAndSet(true)) {
                                C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(wiFiLeaseDisposeResponseFailure.error, "failureV2: failure: MWA WiFi lease dispose failed with error ", ": ", wiFiLeaseDisposeResponseFailure.message));
                                EnumC39930IxD enumC39930IxD = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, wiFiLeaseDisposeResponseFailure.error);
                                if (enumC39930IxD == null) {
                                    enumC39930IxD = EnumC39930IxD.A0B;
                                }
                                AbstractC42006Jte.A05(this.A01, enumC39930IxD);
                            }
                            i5 = 436379744;
                        }
                        C0DX.A09(i5, iA032);
                        i3 = -132041445;
                        C0DX.A09(i3, iA033);
                        return true;
                    }
                    int i6 = parcel.readInt();
                    String string = parcel.readString();
                    iA03 = C0DX.A03(24536131);
                    C24750yX.A0G(string, 1);
                    if (!this.A00.getAndSet(true)) {
                        C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(i6, "failure: MWA WiFi lease dispose failed with error ", ": ", string));
                        EnumC39930IxD enumC39930IxD2 = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, i6);
                        if (enumC39930IxD2 == null) {
                            enumC39930IxD2 = EnumC39930IxD.A0B;
                        }
                        AbstractC42006Jte.A05(this.A01, enumC39930IxD2);
                    }
                    i4 = -734560040;
                }
                C0DX.A09(i4, iA03);
                i3 = -132041445;
                C0DX.A09(i3, iA033);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.WiFiLeaseDisposeCallback");
                i3 = 1487061458;
                C0DX.A09(i3, iA033);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(398026442, iA033);
        return zOnTransact;
    }

    public MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl() {
        int iA03 = C0DX.A03(-1671753379);
        attachInterface(this, "com.meta.wearable.acdc.WiFiLeaseDisposeCallback");
        C0DX.A09(-623269008, iA03);
    }
}
