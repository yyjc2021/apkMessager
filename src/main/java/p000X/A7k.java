package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.aiprofile.xmatcta.UGCAIProfileXMATCTAHandler;
import com.facebook.messaging.business.agent.plugins.consumer.disclaimeradmincta.BusinessAiAgentConsumerDisclaimerAdminMessageCta;
import com.facebook.messaging.channels.plugins.pause.memberpausedchannelhintcard.MemberPausedChannelHintCardImplementation;

/* loaded from: classes5.dex */
public final class A7k implements View.OnClickListener {

    /* renamed from: $t */
    public final int f725$t;
    public final Object A00;
    public final String A01;

    public A7k(String str, Object obj, int i) {
        this.f725$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f725$t) {
            case 0:
                iA05 = C0DX.A05(390582427);
                UGCAIProfileXMATCTAHandler uGCAIProfileXMATCTAHandler = (UGCAIProfileXMATCTAHandler) this.A00;
                Context context = uGCAIProfileXMATCTAHandler.A00;
                FbUserSession fbUserSession = uGCAIProfileXMATCTAHandler.A01;
                String str = this.A01;
                if (C0A0.A00(context) != null) {
                    AbstractC26249CaK.A00(context, fbUserSession, null, str, null);
                }
                i = 806039509;
                break;
            case 1:
                iA05 = C0DX.A05(-632657589);
                BusinessAiAgentConsumerDisclaimerAdminMessageCta businessAiAgentConsumerDisclaimerAdminMessageCta = (BusinessAiAgentConsumerDisclaimerAdminMessageCta) this.A00;
                AbstractC202259ie.A00(businessAiAgentConsumerDisclaimerAdminMessageCta.A00, businessAiAgentConsumerDisclaimerAdminMessageCta.A01, this.A01);
                i = 1580756393;
                break;
            case 2:
                iA05 = C0DX.A05(-1623625865);
                MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation = (MemberPausedChannelHintCardImplementation) this.A00;
                String str2 = this.A01;
                if (str2 != null) {
                    C18O.A0M().A0B(memberPausedChannelHintCardImplementation.A00, new Intent("android.intent.action.VIEW", C0C4.A04(str2)));
                }
                i = -1658665066;
                break;
            default:
                iA05 = C0DX.A05(-1663122515);
                MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation2 = (MemberPausedChannelHintCardImplementation) this.A00;
                String str3 = this.A01;
                C18O.A0M().A0B(memberPausedChannelHintCardImplementation2.A00, new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(str3)));
                i = 1986046667;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
