package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.common.RtcActivityFeatureSetNative;
import com.facebook.rtcactivity.common.RtcActivityStartCallbackNative;
import com.facebook.rtcactivity.common.SessionWithMaster;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class AUL implements Runnable {
    public static final String __redex_internal_original_name = "RtcActivity$1";
    public final /* synthetic */ RtcActivity A00;
    public final /* synthetic */ RtcActivityFeatureSetNative A01;
    public final /* synthetic */ RtcActivityStartCallbackNative A02;

    public AUL(RtcActivity rtcActivity, RtcActivityFeatureSetNative rtcActivityFeatureSetNative, RtcActivityStartCallbackNative rtcActivityStartCallbackNative) {
        this.A00 = rtcActivity;
        this.A02 = rtcActivityStartCallbackNative;
        this.A01 = rtcActivityFeatureSetNative;
    }

    @Override // java.lang.Runnable
    public void run() {
        EffectActivity effectActivity = (EffectActivity) this.A00;
        SessionWithMaster sessionWithMaster = this.A01.getSessionWithMaster();
        effectActivity.A07 = sessionWithMaster;
        if (sessionWithMaster == null || sessionWithMaster.getMasterUserId() == null) {
            C18N.A0I(effectActivity.A04).DBI("com.facebook.expression.activities.effect.EffectActivity", AbstractC10760Rg.A0Z("Session with Master null and activity ", effectActivity.A0A ? "finished" : "active"));
        } else {
            effectActivity.A07.getMasterUserId();
        }
        FbUserSession fbUserSession = effectActivity.A01;
        InterfaceC22260Aig interfaceC22260AigA01 = ((C8QT) C1C7.A04(fbUserSession, 66451)).A01();
        C1917391q c1917391q = (C1917391q) C1C7.A04(fbUserSession, 66494);
        if (interfaceC22260AigA01 != null) {
            C186998qy c186998qy = new C186998qy();
            c186998qy.A00 = effectActivity.A06;
            String str = effectActivity.A08;
            String str2 = effectActivity.mInitiatorUserId;
            Integer num = str.equals(str2) ? C0RG.A0C : C0RG.A0N;
            c186998qy.A01 = num;
            C2N6.A07(num, "effectTrigger");
            c186998qy.A03 = str2;
            interfaceC22260AigA01.Cyc(new A26(c186998qy));
            ((C175558Hj) C1C7.A04(fbUserSession, 66439)).A02(new C193729Cj(effectActivity, 0));
            C24750yX.A0G(effectActivity.mActivityId, 0);
            Iterator it = c1917391q.A01.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }
}
