package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.98r */
/* loaded from: classes5.dex */
public final class C98r {
    public static final InterfaceC22336Ajx A00(CallModel callModel, C49W c49w, InterfaceC22224Ai1 interfaceC22224Ai1) {
        C24750yX.A0G(interfaceC22224Ai1, 0);
        C24750yX.A0G(c49w, 2);
        if (C8R2.A0L(callModel)) {
            if (callModel.selfParticipant.isCaller) {
                return interfaceC22224Ai1.DCY(true, true, ((C40531pn) c49w).A0V);
            }
            if (callModel.inCallState == 2) {
                return interfaceC22224Ai1.DCF(true, true, callModel.inviteRequestedVideo);
            }
        }
        C40531pn c40531pn = (C40531pn) c49w;
        RtcCallStartParams rtcCallStartParams = c40531pn.A08;
        return (rtcCallStartParams != null ? rtcCallStartParams.A00() : null) == C0RG.A0C ? interfaceC22224Ai1.DCI(null, c40531pn.A0V) : callModel.selfParticipant.isCaller ? interfaceC22224Ai1.DCY(true, false, c40531pn.A0V) : callModel.inCallState == 2 ? interfaceC22224Ai1.DCF(true, false, callModel.inviteRequestedVideo) : new C8LH();
    }
}
