package p000X;

import com.facebook.messaging.business.plugins.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger;
import com.facebook.messaging.business.plugins.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LC8 extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f2687$t = 0;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LC8(LeadIntentAutoDetectedQPTrigger leadIntentAutoDetectedQPTrigger, OTw oTw) {
        super("get_lead_intent_thread_to_auto_label");
        this.A01 = leadIntentAutoDetectedQPTrigger;
        this.A00 = oTw;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        int i = this.f2687$t;
        Object obj = this.A01;
        if (i != 0) {
            LeadIntentDetectedQPTrigger.A00((LeadIntentDetectedQPTrigger) obj, (OTw) this.A00);
        } else {
            LeadIntentAutoDetectedQPTrigger.A00((LeadIntentAutoDetectedQPTrigger) obj, (OTw) this.A00);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LC8(LeadIntentDetectedQPTrigger leadIntentDetectedQPTrigger, OTw oTw) {
        super("get_lead_intent_thread_not_already_marked_as_lead");
        this.A01 = leadIntentDetectedQPTrigger;
        this.A00 = oTw;
    }
}
