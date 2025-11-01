package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.rtc.expression.activities.effect.RtcEffectActivityBuilder;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.RtcActivityCoordinatorImpl;
import com.facebook.rtcactivity.interfaces.RtcActivityCancelReason;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback;
import com.facebook.rtcactivity.interfaces.RtcActivityType;
import com.facebook.rtcactivity.interfaces.Version;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AGZ implements RtcActivityCoordinatorCallback {
    public FbUserSession A00;
    public HTL A01;
    public C273418w A02;
    public C4H8 A03;
    public InterfaceC89804Gu A04;
    public RtcActivityCoordinatorImpl A05;

    public ArrayList A00() {
        RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA11 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mInitiatedActivities);
        while (itA11.hasNext()) {
            Object next = itA11.next();
            if (EffectActivity.class.isInstance(next)) {
                arrayListA0t.add(next);
            }
        }
        Iterator itA112 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mRemoteActivities);
        while (itA112.hasNext()) {
            Object next2 = itA112.next();
            if (EffectActivity.class.isInstance(next2)) {
                arrayListA0t.add(next2);
            }
        }
        return arrayListA0t;
    }

    @Override // com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback
    public void onReceivedRequestCancelActivityStart(String str, RtcActivityType rtcActivityType, RtcActivityCancelReason rtcActivityCancelReason) {
        AbstractC93764aE.A13(str, rtcActivityType, rtcActivityCancelReason);
        RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A05;
        if (rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.contains(str)) {
            rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.remove(str);
        } else {
            RtcActivity rtcActivity = (RtcActivity) rtcActivityCoordinatorImpl.mRemoteActivities.get(str);
            if (rtcActivity != null) {
                rtcActivity.finish();
            }
        }
        if (rtcActivityType == RtcActivityType.EFFECT) {
            for (C9a6 c9a6 : ((C175558Hj) C1C7.A04(rtcActivityCoordinatorImpl.mFbUserSession, 66438)).A0C) {
                if (c9a6 instanceof C193729Cj) {
                    C193729Cj c193729Cj = (C193729Cj) c9a6;
                    if (1 - c193729Cj.f664$t == 0 && rtcActivityCancelReason != RtcActivityCancelReason.VIDEO_OFF) {
                        InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = (InteractiveEffectNotificationFeature) c193729Cj.A00;
                        C2BR c2brA0L = AbstractC165617oR.A0L(interactiveEffectNotificationFeature.A05);
                        FbUserSession fbUserSession = interactiveEffectNotificationFeature.A01;
                        Context context = interactiveEffectNotificationFeature.A00;
                        String str2 = ((C175558Hj) C273418w.A0D(interactiveEffectNotificationFeature.A04))._interactiveEffectRequesterId;
                        if (str2 == null) {
                            C24750yX.A0O("_interactiveEffectRequesterId");
                            throw C0RU.createAndThrow();
                        }
                        c2brA0L.A00(context, fbUserSession, C18N.A0a(str2)).A02(new C21195ABz(interactiveEffectNotificationFeature, 4));
                    }
                }
            }
        }
    }

    @Override // com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback
    public void onReceivedRequestStartActivity(String str, RtcActivityType rtcActivityType, Version version, String str2, Map map) {
        RtcEffectActivityBuilder rtcEffectActivityBuilder;
        C24750yX.A0G(str, 0);
        C18Q.A0J(1, rtcActivityType, version, str2, map);
        RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A05;
        rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.add(str2);
        C9c4 c9c4 = (C9c4) AbstractC93754aD.A0l(66257);
        if (rtcActivityType.ordinal() == 10 && (rtcEffectActivityBuilder = (RtcEffectActivityBuilder) AbstractC272018e.A09(c9c4.A00, 69050)) != null) {
            C273418w.A0J(this.A02, new AOI(str2, this, 3), rtcEffectActivityBuilder.buildActivity(this.A00, str, version, str2, map));
        } else if (rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.contains(str2)) {
            rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.remove(str2);
            rtcActivityCoordinatorImpl.declineStartRequestNative(str2, "");
        }
    }
}
