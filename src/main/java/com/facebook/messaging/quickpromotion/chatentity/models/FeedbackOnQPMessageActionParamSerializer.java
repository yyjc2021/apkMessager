package com.facebook.messaging.quickpromotion.chatentity.models;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes5.dex */
public class FeedbackOnQPMessageActionParamSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FeedbackOnQPMessageActionParamSerializer(), FeedbackOnQPMessageActionParam.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FeedbackOnQPMessageActionParam feedbackOnQPMessageActionParam = (FeedbackOnQPMessageActionParam) obj;
        if (feedbackOnQPMessageActionParam == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        boolean z = feedbackOnQPMessageActionParam.positiveFeedback;
        c4mk.A16("positive_feedback");
        c4mk.A1D(z);
        AbstractC39481nm.A0E(c4mk, "qp_id", feedbackOnQPMessageActionParam.qpId);
        c4mk.A0j();
    }
}
