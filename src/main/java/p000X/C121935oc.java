package p000X;

import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.5oc */
/* loaded from: classes4.dex */
public final class C121935oc extends C77873ja {
    public String A00;
    public String A01;

    public C121935oc(CallToAction callToAction) {
        super(callToAction);
        this.A01 = "";
        if (callToAction instanceof AdCallToAction) {
            AdCallToAction adCallToAction = (AdCallToAction) callToAction;
            this.A00 = adCallToAction.A00;
            this.A01 = adCallToAction.A01;
        }
    }
}
