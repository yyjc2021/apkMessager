package p000X;

import android.os.HandlerThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;

/* renamed from: X.8SH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8SH {
    public final /* synthetic */ C8RR A00;

    public C8SH(C8RR c8rr) {
        this.A00 = c8rr;
    }

    public void A00(InterfaceC22301AjO interfaceC22301AjO) {
        String str;
        C24750yX.A0G(interfaceC22301AjO, 0);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("RsysRtcEngine", AbstractC10760Rg.A0Z("onCallAdded from rsys with localCallId: ", interfaceC22301AjO.Awk()), new Object[0]);
        CallContext callContextAdF = interfaceC22301AjO.AdF();
        if (callContextAdF != null) {
            C8RR c8rr = this.A00;
            C273418w.A0G(c8rr.A06);
            String serverInfoData = CallingAppContextUtils.CProxy.getServerInfoData(callContextAdF);
            if (serverInfoData != null) {
                ((C191158zE) C273418w.A0D(c8rr.A08)).A04(serverInfoData, 17);
            }
        }
        C8RR c8rr2 = this.A00;
        String strAwk = interfaceC22301AjO.Awk();
        FbUserSession fbUserSession = c8rr2.A01;
        C24750yX.A0G(fbUserSession, 0);
        C80113nm c80113nmA01 = AbstractC79973nY.A01(fbUserSession, strAwk, false);
        if (C5VI.A01(c8rr2.A00) || c8rr2.A02.A04() != 2 || c8rr2.A0M.A08) {
            C8MU c8mu = c8rr2.A0U;
            if (!C24750yX.areEqual(c8mu != null ? c8mu.A02.Awk() : null, interfaceC22301AjO.Awk())) {
                C8RR.A01(c8rr2);
            }
            if (c8rr2.A0U == null) {
                AbstractC165607oQ.A1T(c78353kW, "RsysRtcEngine", "Updating active call with new incoming call");
                C186958qt c186958qt = (C186958qt) C273418w.A0D(c8rr2.A05);
                CallModel callModelA0i = AbstractC165637oT.A0i(c80113nmA01);
                String str2 = callModelA0i != null ? callModelA0i.sharedCallId : null;
                String strAwk2 = interfaceC22301AjO.Awk();
                C24750yX.A0G(strAwk2, 1);
                int iHashCode = strAwk2.hashCode();
                if (!C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                    C273418w.A0C(c186958qt.A07).markerStart(16252930, iHashCode, false);
                }
                C273418w.A0C(c186958qt.A07).markerPoint(16252930, iHashCode, "on_call_added");
                C186958qt.A07(c186958qt, strAwk2, str2, iHashCode);
                if (c8rr2.A0M.A08) {
                    AbstractC184828mf.A02(interfaceC22301AjO.Awk(), C184808md.A00, C184818me.A00, new C22667ApT(18, c80113nmA01, c8rr2, interfaceC22301AjO), 10000L);
                    return;
                }
                C8RR.A03(c8rr2, interfaceC22301AjO);
                C8MU c8mu2 = new C8MU();
                c8mu2.A02 = interfaceC22301AjO;
                C8RR.A05(c8rr2, c8mu2);
            } else {
                C8RR.A03(c8rr2, interfaceC22301AjO);
                C8MU c8mu3 = c8rr2.A0U;
                if (c8mu3 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (C24750yX.areEqual(c8mu3.A02.Awk(), interfaceC22301AjO.Awk())) {
                    AbstractC165607oQ.A1T(c78353kW, "RsysRtcEngine", "Replacing active pre-call with real call from rsys");
                    c8rr2.A0T = null;
                    C8MU c8mu4 = c8rr2.A0U;
                    if (c8mu4 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (!(c8mu4.A02 instanceof C8L9) && !C24750yX.areEqual(c8mu4.A02.Awk(), interfaceC22301AjO.Awk())) {
                        throw AnonymousClass001.A0P("Calls has to be for the same localCallId");
                    }
                    InterfaceC22301AjO interfaceC22301AjO2 = c8mu4.A02;
                    c8mu4.A02 = interfaceC22301AjO;
                    interfaceC22301AjO2.D0l(null);
                    interfaceC22301AjO2.Cx2(null);
                    interfaceC22301AjO2.A93(c8mu4.A02);
                    c8mu4.A02.D0l(c8mu4.A00);
                    c8mu4.A02.Cx2(c8mu4.A01);
                    C8RR.A04(c8rr2, c8mu4);
                } else if (C18P.A1Z(c8rr2.A0R)) {
                    return;
                } else {
                    str = "VOIPCall";
                }
            }
            interfaceC22301AjO.D76();
            return;
        }
        str = "PSTNCall";
        interfaceC22301AjO.ARD(2, str);
        CallApi callApiAdE = interfaceC22301AjO.AdE();
        if (callApiAdE != null) {
            callApiAdE.removeWhenEnded();
        }
    }

    public void A01(String str) {
        HandlerThread handlerThread;
        C24750yX.A0G(str, 0);
        C8RR c8rr = this.A00;
        if (c8rr.A0V && (handlerThread = ((C8RS) C273418w.A0D(c8rr.A09)).A01) != null) {
            handlerThread.quitSafely();
        }
        C78343kV.A03.A05("RsysRtcEngine", AbstractC10760Rg.A0Z("onCallRemoved from rsys with localCallId: ", str), new Object[0]);
        C8PQ c8pq = (C8PQ) C273418w.A0D(c8rr.A04);
        if (C24750yX.areEqual(c8pq.A02, str)) {
            C8PQ.A00(c8pq, null);
        }
        C186958qt.A06((C186958qt) C273418w.A0D(c8rr.A05), "onCallRemoved from rsys", str.hashCode());
        C8MU c8mu = c8rr.A0U;
        if (C24750yX.areEqual(c8mu != null ? c8mu.A02.Awk() : null, str)) {
            C8RR.A02(c8rr);
        }
    }
}
