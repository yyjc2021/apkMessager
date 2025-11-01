package com.meta.wearable.acdc.sdk.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.meta.wearable.acdc.WiFiLeaseResponse;
import com.meta.wearable.acdc.WiFiLeaseResponseFailure;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.EnumC39930IxD;
import p000X.J67;

/* loaded from: classes8.dex */
public final class MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl extends Binder implements IInterface {
    public final AtomicBoolean A00;
    public final Function1 A01;
    public final /* synthetic */ J67 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl(J67 j67, Function1 function1) {
        this();
        this.A02 = j67;
        int iA03 = C0DX.A03(-341001560);
        this.A01 = function1;
        this.A00 = AbstractC93744aC.A10();
        C0DX.A09(-941314142, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1414861691, C0DX.A03(1121895738));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(284358960);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.WiFiLeaseResponseCallback");
                if (i == 2) {
                    Object objA07 = AnonymousClass002.A07(parcel, WiFiLeaseResponse.CREATOR);
                    int iA0B = AbstractC36440HSv.A0B(objA07, -1886443442);
                    synchronized (this.A02.A03) {
                        try {
                            AbstractC42006Jte.A04(this.A01, objA07);
                        } catch (Throwable th) {
                            C0DX.A09(1836384773, iA0B);
                            throw th;
                        }
                    }
                    C0DX.A09(1128790408, iA0B);
                } else if (i == 3) {
                    int i4 = parcel.readInt();
                    String string = parcel.readString();
                    int iA032 = C0DX.A03(1451390312);
                    C24750yX.A0G(string, 1);
                    synchronized (this.A02.A03) {
                        try {
                            if (!this.A00.getAndSet(true)) {
                                C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(i4, "failure: MWA WiFi lease request failed with error ", ": ", string));
                                EnumC39930IxD enumC39930IxD = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, i4);
                                if (enumC39930IxD == null) {
                                    enumC39930IxD = EnumC39930IxD.A0B;
                                }
                                AbstractC42006Jte.A05(this.A01, enumC39930IxD);
                            }
                        } catch (Throwable th2) {
                            C0DX.A09(-1659234742, iA032);
                            throw th2;
                        }
                    }
                    C0DX.A09(-536428157, iA032);
                } else if (i == 4) {
                    WiFiLeaseResponseFailure wiFiLeaseResponseFailure = (WiFiLeaseResponseFailure) AnonymousClass002.A07(parcel, WiFiLeaseResponseFailure.CREATOR);
                    int iA0B2 = AbstractC36440HSv.A0B(wiFiLeaseResponseFailure, 1741558404);
                    synchronized (this.A02.A03) {
                        try {
                            if (!this.A00.getAndSet(true)) {
                                C39705ItX.A00.mo1e("MwaLinkLeaseClient", AbstractC10760Rg.A0F(wiFiLeaseResponseFailure.error, "failureV2: MWA WiFi lease request failed with error ", ": ", wiFiLeaseResponseFailure.message));
                                EnumEntries enumEntries = EnumC39930IxD.A01;
                                EnumC39930IxD enumC39930IxD2 = (EnumC39930IxD) AbstractC93744aC.A0h(EnumC39930IxD.A00, wiFiLeaseResponseFailure.error);
                                if (enumC39930IxD2 == null) {
                                    enumC39930IxD2 = EnumC39930IxD.A0B;
                                }
                                AbstractC42006Jte.A05(this.A01, enumC39930IxD2);
                            }
                        } catch (Throwable th3) {
                            C0DX.A09(-845359714, iA0B2);
                            throw th3;
                        }
                    }
                    C0DX.A09(1763959392, iA0B2);
                }
                i3 = 1343130868;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.WiFiLeaseResponseCallback");
                i3 = 1301857394;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(188441567, iA03);
        return zOnTransact;
    }

    public MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl() {
        int iA03 = C0DX.A03(1253279393);
        attachInterface(this, "com.meta.wearable.acdc.WiFiLeaseResponseCallback");
        C0DX.A09(-1885957002, iA03);
    }
}
