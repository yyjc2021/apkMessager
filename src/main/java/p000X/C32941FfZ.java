package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;

/* renamed from: X.FfZ */
/* loaded from: classes7.dex */
public final class C32941FfZ {
    public int A00;
    public int A01;
    public Context A02;
    public C273418w A03;
    public EnumC32463FLf A04;
    public String A05;
    public String A06;

    public final void A00(FbUserSession fbUserSession, BroadcastFlowIntentModel broadcastFlowIntentModel) {
        int i;
        C24750yX.A0G(fbUserSession, 1);
        if (broadcastFlowIntentModel != null) {
            String str = broadcastFlowIntentModel instanceof ForwardIntentModel ? ((ForwardIntentModel) broadcastFlowIntentModel).A02 : broadcastFlowIntentModel instanceof TextShareIntentModel ? ((TextShareIntentModel) broadcastFlowIntentModel).A02 : null;
            if (str == null) {
                str = "";
            }
            this.A06 = str;
            this.A04 = broadcastFlowIntentModel.BDW();
            String strA00 = ((C32890FeA) C273418w.A0D(this.A03)).A00(fbUserSession, broadcastFlowIntentModel);
            this.A05 = strA00 != null ? strA00 : "";
            String str2 = broadcastFlowIntentModel.B1c().A05;
            C24750yX.A0C(str2);
            C51R c51r = broadcastFlowIntentModel.B1c().A01;
            C24750yX.A0C(c51r);
            if (str2.equals(C52N.A00(C0RG.A08))) {
                i = 21;
            } else if (str2.equals(C52N.A00(C0RG.A0e))) {
                i = 25;
            } else if (c51r == C51R.A5s) {
                i = 9;
            } else if (c51r == C51R.A5t) {
                i = 26;
            } else if (str2.equals(AbstractC93724aA.A00(92)) || str2.equals(AbstractC22351AkC.A00(167))) {
                i = 5;
            } else {
                if (str2.equals(AbstractC22351AkC.A00(630))) {
                    this.A00 = 1;
                    return;
                }
                i = 0;
            }
            this.A00 = i;
        }
    }
}
