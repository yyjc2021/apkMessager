package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.play_billing.zzq;
import com.google.android.gms.internal.play_billing.zzs;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRC implements ServiceConnection {
    public InterfaceC50498OVp A00;
    public final /* synthetic */ C48736NPk A03;
    public final Object A02 = AnonymousClass001.A0S();
    public boolean A01 = false;

    public /* synthetic */ NRC(C48736NPk c48736NPk, InterfaceC50498OVp interfaceC50498OVp) {
        this.A03 = c48736NPk;
        this.A00 = interfaceC50498OVp;
    }

    public static final void A00(NEj nEj, NRC nrc) {
        synchronized (nrc.A02) {
            InterfaceC50498OVp interfaceC50498OVp = nrc.A00;
            if (interfaceC50498OVp != null) {
                interfaceC50498OVp.Brj(nEj);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzs zzqVar;
        NQ8.A09("BillingClient", "Billing service connected.");
        C48736NPk c48736NPk = this.A03;
        if (iBinder == null) {
            zzqVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
            zzqVar = iInterfaceQueryLocalInterface instanceof zzs ? (zzs) iInterfaceQueryLocalInterface : new zzq(iBinder);
        }
        c48736NPk.A0M = zzqVar;
        CallableC50209OGr callableC50209OGr = new CallableC50209OGr();
        callableC50209OGr.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        O6P o6p = new O6P();
        o6p.A00 = this;
        if (C48736NPk.A02(c48736NPk, o6p, callableC50209OGr) == null) {
            NEj nEjA00 = C48736NPk.A00(c48736NPk);
            C48736NPk.A06(c48736NPk, nEjA00, 25, 6);
            A00(nEjA00, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        NQ8.A0A("BillingClient", "Billing service disconnected.");
        C48736NPk c48736NPk = this.A03;
        OZV ozv = c48736NPk.A04;
        PN5 pn5A00 = PN5.A00();
        C48939Ndj c48939Ndj = (C48939Ndj) ozv;
        if (pn5A00 != null) {
            try {
                C51918PMz c51918PMzA00 = PNB.A00();
                c51918PMzA00.A0A(c48939Ndj.A01);
                c51918PMzA00.A0B(pn5A00);
                c48939Ndj.A00.A00((PNB) c51918PMzA00.A04());
            } catch (Throwable th) {
                NQ8.A0B("BillingLogger", "Unable to log.", th);
            }
        }
        c48736NPk.A0M = null;
        c48736NPk.A0J = 0;
        synchronized (this.A02) {
            InterfaceC50498OVp interfaceC50498OVp = this.A00;
            if (interfaceC50498OVp != null) {
                interfaceC50498OVp.Bri();
            }
        }
    }
}
