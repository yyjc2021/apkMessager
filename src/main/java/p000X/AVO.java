package p000X;

import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.common.RtcActivityStartCode;
import com.facebook.rtcactivity.common.RtcActivityStartResponseCallback;
import com.facebook.rtcactivity.common.RtcRequestedActivitySession;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AVO implements Runnable {
    public static final String __redex_internal_original_name = "RtcActivity$2";
    public final /* synthetic */ RtcActivity A00;
    public final /* synthetic */ RtcActivityStartCode A01;
    public final /* synthetic */ RtcActivityStartResponseCallback A02;
    public final /* synthetic */ RtcRequestedActivitySession A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public AVO(RtcActivity rtcActivity, RtcActivityStartCode rtcActivityStartCode, RtcActivityStartResponseCallback rtcActivityStartResponseCallback, RtcRequestedActivitySession rtcRequestedActivitySession, String str, String str2) {
        this.A00 = rtcActivity;
        this.A04 = str;
        this.A01 = rtcActivityStartCode;
        this.A03 = rtcRequestedActivitySession;
        this.A02 = rtcActivityStartResponseCallback;
        this.A05 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Set set;
        Set waitingForPeers;
        RtcActivity rtcActivity = this.A00;
        String str = this.A04;
        RtcActivityStartCode rtcActivityStartCode = this.A01;
        RtcRequestedActivitySession rtcRequestedActivitySession = this.A03;
        RtcActivityStartResponseCallback rtcActivityStartResponseCallback = this.A02;
        String str2 = this.A05;
        EffectActivity effectActivity = (EffectActivity) rtcActivity;
        int iOrdinal = rtcActivityStartCode.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                C18N.A14(effectActivity.A05).execute(new RunnableC21630AUc(effectActivity, (C1917391q) C1C7.A04(effectActivity.A01, 66494), str, str2));
                C200379e8 c200379e8 = effectActivity.A02;
                C24750yX.A0G(str, 0);
                set = c200379e8.A03;
            }
            waitingForPeers = rtcRequestedActivitySession.getWaitingForPeers();
            AnonymousClass066.A00(waitingForPeers);
            if (waitingForPeers.isEmpty()) {
                return;
            }
            Set acceptedPeers = rtcRequestedActivitySession.getAcceptedPeers();
            AnonymousClass066.A00(acceptedPeers);
            if (acceptedPeers.isEmpty()) {
                rtcActivityStartResponseCallback.abort();
            } else {
                rtcActivityStartResponseCallback.readyToStartWithFeatures(new SingletonImmutableSet("SessionWithMaster"));
            }
            EffectActivity.A00(effectActivity.A01, effectActivity, rtcRequestedActivitySession);
            return;
        }
        C200379e8 c200379e82 = effectActivity.A02;
        C24750yX.A0G(str, 0);
        set = c200379e82.A01;
        set.add(str);
        waitingForPeers = rtcRequestedActivitySession.getWaitingForPeers();
        AnonymousClass066.A00(waitingForPeers);
        if (waitingForPeers.isEmpty()) {
        }
    }
}
