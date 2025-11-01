package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class JXJ {
    public InterfaceC44542KyO A00;
    public ListenableFuture A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;

    public JXJ() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        this.A09 = AbstractC22352AkD.A0J(contextA00, 16826);
        this.A04 = AbstractC93744aC.A0F();
        this.A07 = ECG.A0B();
        this.A03 = AbstractC93744aC.A0H();
        this.A05 = AbstractC36437HSs.A0g();
        this.A06 = AbstractC36436HSr.A0X();
        this.A08 = C271818c.A00(16860);
        this.A00 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A00(FbUserSession fbUserSession, InterfaceC44542KyO interfaceC44542KyO, int i) {
        boolean z;
        ListenableFuture listenableFuture = this.A01;
        if (listenableFuture != null) {
            z = listenableFuture.isDone() ? false : true;
        }
        if (z) {
            C0M4 c0m4 = this.A06;
            C18N.A0V(c0m4).markerPoint(238954909, i, "on_progress_fetch");
            if (interfaceC44542KyO != null) {
                InterfaceC44542KyO interfaceC44542KyO2 = this.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                if (interfaceC44542KyO2 != null) {
                    quickPerformanceLoggerA0V.markerPoint(238954909, i, "optin_callback_already_exists");
                    interfaceC44542KyO.onCancel();
                } else {
                    quickPerformanceLoggerA0V.markerPoint(238954909, i, "wait_fetch_optin_callback_set");
                    this.A00 = interfaceC44542KyO;
                }
            }
        } else {
            C0M4 c0m42 = this.A06;
            C18N.A0V(c0m42).markerPoint(238954909, i, "on_no_progress_fetch");
            if (interfaceC44542KyO != null) {
                C18N.A0V(c0m42).markerPoint(238954909, i, "set_requested_callback");
                this.A00 = interfaceC44542KyO;
            }
            C0M4 c0m43 = this.A09;
            CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m43.get()).A00();
            String strA0v = AbstractC36438HSt.A0v(c0m43);
            QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(c0m42);
            String strA04 = C36881iW.A04(this.A05);
            String string = carrierAndSimMccMncA00.toString();
            boolean zA03 = ((C59282m8) this.A08.get()).A03();
            C24750yX.A0G(quickPerformanceLoggerA0V2, 0);
            quickPerformanceLoggerA0V2.markerAnnotate(238954909, i, "carrier_id_before_server_request", strA04);
            quickPerformanceLoggerA0V2.markerAnnotate(238954909, i, "network_key_before_server_request", string);
            quickPerformanceLoggerA0V2.markerAnnotate(238954909, i, "network_type_before_server_request", strA0v);
            quickPerformanceLoggerA0V2.markerAnnotate(238954909, i, "is_unknown_state_before_server_request", zA03);
            C64352vo c64352voA00 = C64352vo.A00(135);
            c64352voA00.A07(AbstractC76793hO.A00(216), Double.valueOf(Double.parseDouble(C0CS.A07(this.A02.getResources()))));
            CarrierAndSimMccMnc.MccMncPair mccMncPair = carrierAndSimMccMncA00.A00;
            c64352voA00.A08("carrier_mcc", mccMncPair.A00);
            c64352voA00.A08("carrier_mnc", mccMncPair.A01);
            CarrierAndSimMccMnc.MccMncPair mccMncPair2 = carrierAndSimMccMncA00.A01;
            c64352voA00.A08("sim_mcc", mccMncPair2.A00);
            c64352voA00.A08("sim_mnc", mccMncPair2.A01);
            c64352voA00.A08("interface", strA0v);
            c64352voA00.A0B(AbstractC93724aA.A00(1240), false);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            AbstractC93754aD.A1B(c84793wtA00, false);
            C18N.A0V(c0m42).markerPoint(238954909, i, "on_before_fetch_start");
            SettableFuture settableFutureA06 = AbstractC36439HSu.A0O(fbUserSession, c84793wtA00).A06(c84793wtA00);
            this.A01 = settableFutureA06;
            C1E6.A0C(this.A07, new H8L(i, 6, fbUserSession, this), settableFutureA06);
        }
    }
}
