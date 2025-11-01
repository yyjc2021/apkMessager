package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.push.negativefeedback.PushNegativeFeedbackFbJobIntentService;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class OC0 implements Runnable {
    public static final String __redex_internal_original_name = "PushNegativeFeedbackFbJobIntentService$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ PushNegativeFeedbackFbJobIntentService A01;

    public OC0(FbUserSession fbUserSession, PushNegativeFeedbackFbJobIntentService pushNegativeFeedbackFbJobIntentService) {
        this.A01 = pushNegativeFeedbackFbJobIntentService;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        PushNegativeFeedbackFbJobIntentService pushNegativeFeedbackFbJobIntentService = this.A01;
        Iterator it = pushNegativeFeedbackFbJobIntentService.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC164867mt) it.next()).Cr0("alarm");
        }
        C112595Pn c112595Pn = (C112595Pn) ECG.A0t(pushNegativeFeedbackFbJobIntentService.A01);
        ((C5JG) c112595Pn.A00.get()).A00.A01(C112595Pn.A00(AbstractC44810L6p.A05(c112595Pn.A01)));
    }
}
