package p000X;

import android.app.Activity;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final /* synthetic */ class AXH extends C0L1 implements C08R {
    public AXH(Object obj) {
        super(5, obj, C8GQ.class, "handleRelease", "handleRelease(Lcom/facebook/messaging/rtc/incall/camerastatecoordinator/CameraPauseRequestImpl;ZLjava/lang/String;Landroid/app/Activity;Lcom/google/common/util/concurrent/FutureCallback;)V", 0);
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C201089gN c201089gN = (C201089gN) obj;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        String str = (String) obj3;
        Activity activity = (Activity) obj4;
        C4LW c4lw = (C4LW) obj5;
        C24750yX.A0H(c201089gN, 0, str);
        C8GQ c8gq = (C8GQ) this.receiver;
        List list = c8gq.A02;
        if (list.contains(c201089gN)) {
            list.remove(c201089gN);
            AbstractC78323kT.A02("release_camera_pause_request", C17700kr.A00, AbstractC93754aD.A0y("attempt_camera_restart", String.valueOf(c201089gN.A02), C18N.A17(FalcoACSProvider.TAG, str)));
            if (c201089gN.A02 && list.isEmpty()) {
                C8BY c8byA0v = AbstractC165627oS.A0v(c8gq.A00);
                Integer num = C0RG.A00;
                if (zA1U) {
                    C24750yX.A0G(num, 0);
                    C2AA.A02(new C187318rZ((Function1) C8FI.A00, 14), C8BY.A07(activity, c8byA0v, c4lw, num, str, false), C1E5.A01);
                } else {
                    c8byA0v.A0j(num, str);
                }
            }
        } else {
            C78343kV.A03.A05("CameraStateCoordinator", "releasePause called on request that is not being tracked: %s", str);
        }
        return C0Es.A00;
    }
}
