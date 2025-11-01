package p000X;

import com.facebook.rtcactivity.interfaces.RtcActivityCancelReason;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback;
import com.facebook.rtcactivity.interfaces.RtcActivityType;
import com.facebook.rtcactivity.interfaces.Version;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AGY implements RtcActivityCoordinatorCallback {
    public C273418w A00;
    public RtcActivityCoordinatorCallback A01;

    @Override // com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback
    public void onReceivedRequestCancelActivityStart(String str, RtcActivityType rtcActivityType, RtcActivityCancelReason rtcActivityCancelReason) {
        AbstractC93764aE.A13(str, rtcActivityType, rtcActivityCancelReason);
        C273418w.A0E(this.A00).execute(new RunnableC21643AUp(this, rtcActivityCancelReason, rtcActivityType, str));
    }

    @Override // com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback
    public void onReceivedRequestStartActivity(String str, RtcActivityType rtcActivityType, Version version, String str2, Map map) {
        C24750yX.A0G(str, 0);
        C18Q.A0J(1, rtcActivityType, version, str2, map);
        C273418w.A0E(this.A00).execute(new AVP(this, rtcActivityType, version, str2, str, map));
    }
}
