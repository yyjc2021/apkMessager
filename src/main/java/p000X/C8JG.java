package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.rsys.screenshare.gen.PeerScreenShareStates;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;

/* renamed from: X.8JG, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8JG {
    public static final C189438w9 A00(C80023nd c80023nd) {
        C24750yX.A0G(c80023nd, 0);
        C189438w9 c189438w9 = (C189438w9) c80023nd.A00(C189438w9.class);
        return c189438w9 == null ? new C189438w9(false, 0) : c189438w9;
    }

    public static final boolean A01(C80023nd c80023nd, String str) {
        CallModel callModel;
        CallParticipant callParticipantA03;
        ParticipantMediaState participantMediaState;
        C24750yX.A0G(c80023nd, 0);
        C24750yX.A0G(str, 1);
        return (!A02(c80023nd, str) || (callModel = (CallModel) c80023nd.A00(CallModel.class)) == null || (callParticipantA03 = C8R2.A03(callModel, str)) == null || (participantMediaState = callParticipantA03.mediaState) == null || !AbstractC185628o9.A01(participantMediaState)) ? false : true;
    }

    @NeverInline
    public static final boolean A02(C80023nd c80023nd, String str) {
        ScreenShareModel screenShareModel;
        PeerScreenShareStates peerScreenShareStates;
        HashSet hashSet;
        C24750yX.A0G(c80023nd, 0);
        C24750yX.A0G(str, 1);
        try {
            screenShareModel = (ScreenShareModel) c80023nd.A00(ScreenShareModel.class);
        } catch (UnsatisfiedLinkError unused) {
        }
        return (screenShareModel == null || (peerScreenShareStates = screenShareModel.peerStates) == null || (hashSet = peerScreenShareStates.screenSharingPeers) == null || !hashSet.contains(str)) ? false : true;
    }

    @NeverInline
    public static boolean A03(HTN htn) {
        return A00((C80023nd) htn.AqB().invoke()).A00();
    }
}
