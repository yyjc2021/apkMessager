package com.meta.wearable.acdc.sdk.registrar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.meta.wearable.acdc.AppUnregistrationResponseFailure;
import com.meta.wearable.acdc.AppUnregistrationResponseSuccess;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42006Jte;
import p000X.AbstractC42362K4q;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.C41798Jnl;
import p000X.C42887KPm;
import p000X.EnumC39931IxE;

/* loaded from: classes8.dex */
public final class ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl extends Binder implements IInterface {
    public final AtomicBoolean A00;
    public final Function1 A01;
    public final /* synthetic */ C42887KPm A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl(C42887KPm c42887KPm, Function1 function1) {
        this();
        C24750yX.A0G(function1, 2);
        this.A02 = c42887KPm;
        int iA03 = C0DX.A03(-225884663);
        this.A01 = function1;
        this.A00 = AbstractC93744aC.A10();
        C0DX.A09(-358528922, iA03);
    }

    private final void A00(AppUnregistrationResponseFailure appUnregistrationResponseFailure, String str) {
        int iA03 = C0DX.A03(742652650);
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(": App unregistration failed with error ");
        sbA0n.append(appUnregistrationResponseFailure.error);
        sbA0n.append(": ");
        AbstractC42362K4q.A04(c39705ItX, appUnregistrationResponseFailure.message, "ACDCSecureRegistrarDelegate", sbA0n);
        Object objA0h = AbstractC93744aC.A0h(EnumC39931IxE.A00, appUnregistrationResponseFailure.error);
        if (objA0h == null) {
            objA0h = EnumC39931IxE.A0K;
        }
        if (objA0h == EnumC39931IxE.A0H) {
            c39705ItX.mo3i("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0Z(str, ": Manifest verification failed, clearing manifest and private key"));
            Object obj = C42887KPm.A04;
            C42887KPm c42887KPm = this.A02;
            synchronized (obj) {
                try {
                    C41798Jnl c41798Jnl = c42887KPm.A01;
                    Object obj2 = C41798Jnl.A06;
                    synchronized (obj2) {
                        c41798Jnl.A00.A01();
                        c41798Jnl.A01.A01();
                    }
                    synchronized (obj2) {
                        c41798Jnl.A04.A01();
                        c41798Jnl.A03.A01();
                    }
                } catch (Throwable th) {
                    C0DX.A09(469958535, iA03);
                    throw th;
                }
            }
        }
        AbstractC42006Jte.A05(this.A01, objA0h);
        C0DX.A09(-1941077873, iA03);
    }

    private final void A01(String str) {
        C0Es c0Es;
        int iA03 = C0DX.A03(-974961029);
        C39705ItX.A00.mo3i("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0Z(str, ": App unregistration succeeded."));
        Object obj = C42887KPm.A04;
        C42887KPm c42887KPm = this.A02;
        synchronized (obj) {
            try {
                C41798Jnl c41798Jnl = c42887KPm.A01;
                Object obj2 = C41798Jnl.A06;
                synchronized (obj2) {
                    c41798Jnl.A00.A01();
                    c41798Jnl.A01.A01();
                }
                synchronized (obj2) {
                    c41798Jnl.A04.A01();
                    c41798Jnl.A03.A01();
                }
                c0Es = C0Es.A00;
            } catch (Throwable th) {
                C0DX.A09(664827116, iA03);
                throw th;
            }
        }
        AbstractC42006Jte.A04(this.A01, c0Es);
        C0DX.A09(1735995455, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-202652983, C0DX.A03(-830536495));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03;
        int i4;
        int iA032 = C0DX.A03(-1920263587);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.meta.wearable.acdc.AppUnregistrationCallback");
                if (i == 2) {
                    iA03 = C0DX.A03(1572481327);
                    if (!this.A00.getAndSet(true)) {
                        A01("success");
                    }
                    i4 = -1484727923;
                } else if (i == 3) {
                    int i5 = parcel.readInt();
                    String string = parcel.readString();
                    iA03 = C0DX.A03(-1354276879);
                    C24750yX.A0G(string, 1);
                    if (!this.A00.getAndSet(true)) {
                        A00(new AppUnregistrationResponseFailure(i5, string), "failure");
                    }
                    i4 = 1567729017;
                } else if (i == 4) {
                    iA03 = AbstractC36440HSv.A0B(AnonymousClass002.A07(parcel, AppUnregistrationResponseSuccess.CREATOR), 1564688683);
                    if (!this.A00.getAndSet(true)) {
                        A01("successV2");
                    }
                    i4 = -2031409186;
                } else if (i == 5) {
                    AppUnregistrationResponseFailure appUnregistrationResponseFailure = (AppUnregistrationResponseFailure) AnonymousClass002.A07(parcel, AppUnregistrationResponseFailure.CREATOR);
                    iA03 = AbstractC36440HSv.A0B(appUnregistrationResponseFailure, 1955853980);
                    if (!this.A00.getAndSet(true)) {
                        A00(appUnregistrationResponseFailure, "failureV2");
                    }
                    i4 = 1370296196;
                }
                C0DX.A09(i4, iA03);
                i3 = -1104217189;
                C0DX.A09(i3, iA032);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.meta.wearable.acdc.AppUnregistrationCallback");
                i3 = 1474949717;
                C0DX.A09(i3, iA032);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(110016502, iA032);
        return zOnTransact;
    }

    public ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl() {
        int iA03 = C0DX.A03(-424659095);
        attachInterface(this, "com.meta.wearable.acdc.AppUnregistrationCallback");
        C0DX.A09(-1937977611, iA03);
    }
}
