package p000X;

import android.content.Context;
import android.telecom.Connection;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.view.gen.ViewProxy;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import java.util.Map;

/* renamed from: X.8O2 */
/* loaded from: classes5.dex */
public final class C8O2 extends ViewProxy {
    public InterfaceC21977Ada A00;
    public Integer A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C80113nm A05;
    public final Context A06;
    public final FbUserSession A07;
    public volatile AbstractC186988qx A08;
    public volatile boolean A09;

    public C8O2(Context context, FbUserSession fbUserSession, C80113nm c80113nm) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c80113nm, 3);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A05 = c80113nm;
        this.A02 = C273318u.A01(context, 68176);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66400);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
    }

    @Override // com.facebook.rsys.view.gen.ViewProxy
    public void handleModels(Map map) {
        C174218Bn c174218Bn;
        String str;
        C24750yX.A0G(map, 0);
        this.A02.A00.get();
        C176888Pk c176888Pk = new C176888Pk(map);
        this.A08 = c176888Pk;
        State stateA00 = C8QV.A00(c176888Pk);
        int i = stateA00.callState;
        Integer num = this.A01;
        if (num == null || num.intValue() != i) {
            this.A01 = Integer.valueOf(i);
            C78343kV.A03.A05("ViewProxyImpl", AbstractC10760Rg.A0F(i, "CallState transition: ", " for ", this.A05.A04), new Object[0]);
        }
        C80113nm c80113nm = this.A05;
        if (c80113nm.A02()) {
            String str2 = c80113nm.A04;
            List listA07 = C24750yX.A07("error");
            C03R c03rA17 = C18N.A17("call_state", String.valueOf(stateA00.callState));
            CallModel callModelA01 = C8QN.A01(c176888Pk);
            AbstractC78323kT.A01("rsys_models_received_after_rpstore_finalized", str2, null, listA07, C05A.A0D(c03rA17, C18N.A17("in_call_state", String.valueOf(callModelA01 != null ? Integer.valueOf(callModelA01.inCallState) : StrictModeDI.empty))), true);
        }
        c80113nm.A00.invoke(c176888Pk);
        C0M4 c0m4 = this.A03.A00;
        if (((C174218Bn) c0m4.get()).A08 && (str = (c174218Bn = (C174218Bn) c0m4.get()).A07) != null) {
            InterfaceC881448s interfaceC881448s = State.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            State state = (State) c176888Pk.A06(interfaceC881448s);
            CallModel callModelA012 = C8QN.A01(c176888Pk);
            if (callModelA012 != null) {
                String str3 = state.localCallId;
                Map map2 = c174218Bn.A0D;
                if (C24750yX.areEqual(str3, map2.get(c174218Bn.A07)) && state.isActive) {
                    Integer num2 = c174218Bn.A06;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        C78333kU c78333kU = C78333kU.A00;
                        c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0V("setting pre connect audio route: ", iIntValue), null);
                        C8CK c8ck = c174218Bn.A03;
                        if (c8ck != null) {
                            C8SN c8snA00 = C8CK.A00(c8ck, str);
                            if (c8snA00 == null) {
                                c78333kU.A03("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("setAudioRoute no-op | callId: ", str));
                            } else {
                                c8snA00.setAudioRoute(iIntValue);
                            }
                            c174218Bn.A06 = null;
                        }
                        C24750yX.A0O("selfManagedConnectionManager");
                        throw C0RU.createAndThrow();
                    }
                    if (state.callState == 4) {
                        C8CK c8ck2 = c174218Bn.A03;
                        if (c8ck2 != null) {
                            c8ck2.A06(str);
                            map2.remove(str);
                            c174218Bn.A07 = null;
                            c174218Bn.A09 = false;
                        }
                        C24750yX.A0O("selfManagedConnectionManager");
                        throw C0RU.createAndThrow();
                    }
                    int i2 = c174218Bn.A00;
                    int i3 = callModelA012.inCallState;
                    if (i2 != i3 && (i3 == 5 || i3 == 7)) {
                        int i4 = callModelA012.initialDirection;
                        C8CK c8ck3 = c174218Bn.A03;
                        if (i4 != 1) {
                            if (c8ck3 != null) {
                                Connection connection = (Connection) c8ck3.A01.get(str);
                                if (connection != null) {
                                    C78333kU.A01("RtcSelfManagedConnection", "onOutgoingCallActive");
                                    connection.setActive();
                                }
                            }
                            C24750yX.A0O("selfManagedConnectionManager");
                            throw C0RU.createAndThrow();
                        }
                        if (c8ck3 != null) {
                            C8SN c8sn = (C8SN) c8ck3.A01.get(str);
                            if (c8sn == null) {
                                C78333kU.A00.A06("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("onCallAnswered: cannot answer, no matching connection with call ID ", str), null);
                            } else {
                                int state2 = c8sn.getState();
                                C78333kU.A01("RtcSelfManagedConnection", "onAnswerFromApp");
                                c8sn.setActive();
                                c8sn.setAudioModeIsVoip(true);
                                if (state2 != 4) {
                                    c8sn.A01.A07(c8sn.A02, 1);
                                }
                            }
                        }
                        C24750yX.A0O("selfManagedConnectionManager");
                        throw C0RU.createAndThrow();
                    }
                    c174218Bn.A00 = callModelA012.inCallState;
                }
            }
        }
        if (!this.A09) {
            C78343kV.A03.A05("ViewProxyImpl", "Ignoring models for inactive call", new Object[0]);
            return;
        }
        ((C40561pr) this.A04.A00.get()).A05(c176888Pk);
        InterfaceC21977Ada interfaceC21977Ada = this.A00;
        if (interfaceC21977Ada != null) {
            interfaceC21977Ada.CHA(c176888Pk);
        }
    }
}
