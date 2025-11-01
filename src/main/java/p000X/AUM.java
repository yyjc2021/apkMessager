package p000X;

import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.common.RtcActivityStartResponseCallback;
import com.facebook.rtcactivity.common.RtcRequestedActivitySession;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AUM implements Runnable {
    public static final String __redex_internal_original_name = "RtcActivity$4";
    public final /* synthetic */ RtcActivity A00;
    public final /* synthetic */ RtcActivityStartResponseCallback A01;
    public final /* synthetic */ RtcRequestedActivitySession A02;

    public AUM(RtcActivity rtcActivity, RtcActivityStartResponseCallback rtcActivityStartResponseCallback, RtcRequestedActivitySession rtcRequestedActivitySession) {
        this.A00 = rtcActivity;
        this.A02 = rtcRequestedActivitySession;
        this.A01 = rtcActivityStartResponseCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        RtcActivity rtcActivity = this.A00;
        RtcRequestedActivitySession rtcRequestedActivitySession = this.A02;
        RtcActivityStartResponseCallback rtcActivityStartResponseCallback = this.A01;
        EffectActivity effectActivity = (EffectActivity) rtcActivity;
        Set acceptedPeers = rtcRequestedActivitySession.getAcceptedPeers();
        AnonymousClass066.A00(acceptedPeers);
        if (acceptedPeers.isEmpty()) {
            rtcActivityStartResponseCallback.abort();
            if (effectActivity.mInitiatorUserId.equals(effectActivity.A08)) {
                C18N.A14(effectActivity.A05).execute(new ARN(effectActivity, (C1917391q) C1C7.A04(effectActivity.A01, 66494)));
            }
        } else if (effectActivity.mInitiatorUserId.equals(effectActivity.A08)) {
            rtcActivityStartResponseCallback.readyToStartWithFeatures(new SingletonImmutableSet("SessionWithMaster"));
        }
        EffectActivity.A00(effectActivity.A01, effectActivity, rtcRequestedActivitySession);
    }
}
