package p000X;

import android.os.Handler;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.2mw, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2mw extends PhoneStateListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C59202lr A01;
    public final /* synthetic */ InterfaceC90164Io A02;

    public C2mw(FbUserSession fbUserSession, C59202lr c59202lr, InterfaceC90164Io interfaceC90164Io) {
        this.A01 = c59202lr;
        this.A02 = interfaceC90164Io;
        this.A00 = fbUserSession;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCellLocationChanged(CellLocation cellLocation) {
        C59202lr c59202lr = this.A01;
        ImmutableSet immutableSet = C59202lr.A0M;
        c59202lr.A00 = ((C0Js) c59202lr.A05.get()).now();
        if (!((MobileConfigUnsafeContext) this.A02).Ac4(36312488198870233L)) {
            C59202lr.A02(c59202lr);
            c59202lr.A06();
        } else {
            final FbUserSession fbUserSession = this.A00;
            ((Handler) c59202lr.A07.get()).post(C0w1.A01(new Runnable() { // from class: X.3u9
                public static final String __redex_internal_original_name = "CarrierMonitor$1$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C59202lr c59202lr2 = this.A01;
                    C59202lr.A02(c59202lr2);
                    c59202lr2.A06();
                }
            }, "CarrierMonitor", 0));
        }
    }

    @Override // android.telephony.PhoneStateListener
    public void onServiceStateChanged(ServiceState serviceState) {
        if (!((MobileConfigUnsafeContext) this.A02).Ac4(36312488198870233L)) {
            C59202lr.A02(this.A01);
            return;
        }
        final FbUserSession fbUserSession = this.A00;
        Runnable runnable = new Runnable() { // from class: X.3pQ
            public static final String __redex_internal_original_name = "CarrierMonitor$1$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C59202lr.A02(this.A01);
            }
        };
        C59202lr c59202lr = this.A01;
        ImmutableSet immutableSet = C59202lr.A0M;
        ((Handler) c59202lr.A07.get()).post(C0w1.A01(runnable, "CarrierMonitor", 0));
    }
}
