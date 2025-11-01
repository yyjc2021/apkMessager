package com.facebookpay.offsite.models.message;

import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C18N;

/* loaded from: classes9.dex */
public final class OffsiteInitAvailabilityRequest {
    public static final OffsiteInitAvailabilityRequest INSTANCE = new OffsiteInitAvailabilityRequest();

    public final PaymentRequest buildInitAvailabilityRequest() {
        return new PaymentRequest("", new PaymentRequestContent(new PaymentDetails(null, AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), null, null, null, null, null, null, null, null), new PaymentOptions(true, true, true, true, true, null, null, null, true, null, null, null, null, null, null), new PaymentConfiguration("", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, C05A.A0E(), null, null, null, "", "", C18N.A13(PaymentUXFlags.META_CHECKOUT), null, null, null, null)), System.currentTimeMillis(), null, MessageType$Companion.AVAILABLE_INIT_REQUEST, null);
    }
}
