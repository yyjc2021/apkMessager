package com.meta.wearable.acdc.sdk.registrar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.facebook.wearable.airshield.security.PublicKey;
import com.meta.wearable.acdc.AppRegistrationResponseFailure;
import com.meta.wearable.acdc.AppRegistrationResponseSuccess;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.C40463JFg;
import p000X.C41798Jnl;
import p000X.C42887KPm;
import p000X.EnumC39931IxE;

/* loaded from: classes8.dex */
public final class ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl extends Binder implements IInterface {
    public final AtomicBoolean A00;
    public final Function1 A01;
    public final /* synthetic */ C42887KPm A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl(C42887KPm c42887KPm, Function1 function1) {
        this();
        C24750yX.A0G(function1, 2);
        this.A02 = c42887KPm;
        int iA03 = C0DX.A03(-1159843984);
        this.A01 = function1;
        this.A00 = AbstractC93744aC.A10();
        C0DX.A09(-2133688494, iA03);
    }

    private final void A00(AppRegistrationResponseSuccess appRegistrationResponseSuccess, String str) {
        int i;
        int iA03 = C0DX.A03(1783833864);
        Object obj = C42887KPm.A04;
        C42887KPm c42887KPm = this.A02;
        synchronized (obj) {
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(appRegistrationResponseSuccess.manifestPfd);
                int iAvailable = autoCloseInputStream.available();
                C39705ItX c39705ItX = C39705ItX.A00;
                c39705ItX.mo3i("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0G(iAvailable, str, ": Manifest received from MWA is ", " bytes"));
                if (iAvailable < 0) {
                    c39705ItX.mo1e("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0Z(str, ": Manifest received from MWA is an invalid amount of bytes"));
                    AbstractC42006Jte.A05(this.A01, EnumC39931IxE.A0G);
                    i = 1345248257;
                } else {
                    byte[] bArr = new byte[iAvailable];
                    autoCloseInputStream.read(bArr);
                    C41798Jnl c41798Jnl = c42887KPm.A01;
                    C40463JFg c40463JFg = PublicKey.Companion;
                    byte[] bArr2 = appRegistrationResponseSuccess.authorityPublicKey;
                    C24750yX.A0B(bArr2);
                    PublicKey publicKey = new PublicKey(null);
                    publicKey.setRaw(bArr2);
                    synchronized (C41798Jnl.A06) {
                        c41798Jnl.A04.A02(publicKey);
                        c41798Jnl.A03.A02(publicKey);
                    }
                    c41798Jnl.A03(bArr);
                    AbstractC42006Jte.A04(this.A01, C0Es.A00);
                    i = -1147560748;
                }
            } catch (Throwable th) {
                C0DX.A09(1957291099, iA03);
                throw th;
            }
        }
        C0DX.A09(i, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1764797263, C0DX.A03(-1455040085));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03;
        int i4;
        int iA032 = C0DX.A03(1183738480);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.AppRegistrationCallback");
                if (i == 2) {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) AnonymousClass002.A07(parcel, ParcelFileDescriptor.CREATOR);
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    iA03 = C0DX.A03(-1936627487);
                    AbstractC93754aD.A1N(parcelFileDescriptor, bArrCreateByteArray, 1);
                    if (!this.A00.getAndSet(true)) {
                        A00(new AppRegistrationResponseSuccess(parcelFileDescriptor, bArrCreateByteArray), "success");
                    }
                    i4 = 990382156;
                } else if (i == 3) {
                    int i5 = parcel.readInt();
                    String string = parcel.readString();
                    iA03 = C0DX.A03(1301885591);
                    C24750yX.A0G(string, 1);
                    if (!this.A00.getAndSet(true)) {
                        C39705ItX.A00.mo1e("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0F(i5, "failure: App registration failed with error ", ": ", string));
                        Object objA0h = AbstractC93744aC.A0h(EnumC39931IxE.A00, i5);
                        if (objA0h == null) {
                            objA0h = EnumC39931IxE.A0K;
                        }
                        AbstractC42006Jte.A05(this.A01, objA0h);
                    }
                    i4 = -1353594517;
                } else if (i == 4) {
                    AppRegistrationResponseSuccess appRegistrationResponseSuccess = (AppRegistrationResponseSuccess) AnonymousClass002.A07(parcel, AppRegistrationResponseSuccess.CREATOR);
                    iA03 = AbstractC36440HSv.A0B(appRegistrationResponseSuccess, -1938110849);
                    if (!this.A00.getAndSet(true)) {
                        A00(appRegistrationResponseSuccess, "successV2");
                    }
                    i4 = 1647460113;
                } else if (i == 5) {
                    AppRegistrationResponseFailure appRegistrationResponseFailure = (AppRegistrationResponseFailure) AnonymousClass002.A07(parcel, AppRegistrationResponseFailure.CREATOR);
                    iA03 = AbstractC36440HSv.A0B(appRegistrationResponseFailure, -1806465748);
                    if (!this.A00.getAndSet(true)) {
                        C39705ItX.A00.mo1e("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0F(appRegistrationResponseFailure.error, "failureV2: App registration failed with error ", ": ", appRegistrationResponseFailure.message));
                        Object objA0h2 = AbstractC93744aC.A0h(EnumC39931IxE.A00, appRegistrationResponseFailure.error);
                        if (objA0h2 == null) {
                            objA0h2 = EnumC39931IxE.A0K;
                        }
                        AbstractC42006Jte.A05(this.A01, objA0h2);
                    }
                    i4 = 758126743;
                }
                C0DX.A09(i4, iA03);
                i3 = -1046093024;
                C0DX.A09(i3, iA032);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.AppRegistrationCallback");
                i3 = 316456837;
                C0DX.A09(i3, iA032);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(772588721, iA032);
        return zOnTransact;
    }

    public ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl() {
        int iA03 = C0DX.A03(-667183151);
        attachInterface(this, "com.meta.wearable.acdc.AppRegistrationCallback");
        C0DX.A09(465586586, iA03);
    }
}
