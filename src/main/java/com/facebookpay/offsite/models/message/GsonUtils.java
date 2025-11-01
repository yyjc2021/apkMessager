package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.QQB;

/* loaded from: classes9.dex */
public final class GsonUtils {
    public static final GsonUtils INSTANCE = new GsonUtils();
    public static final Gson defaultGson = new Gson();

    public static /* synthetic */ Gson deserializerGson$default(GsonUtils gsonUtils, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return gsonUtils.deserializerGson(str);
    }

    public final Gson deserializerGson(String str) {
        QQB qqb = new QQB();
        qqb.A06 = true;
        qqb.A01(new OffsiteTypeAdapterFactory(str));
        return qqb.A00();
    }

    public final String getMessageType(String str) {
        C24750yX.A0G(str, 0);
        return ((BaseMessage) defaultGson.A06(str, BaseMessage.class)).messageType;
    }

    public final String getToEncryptionKey(String str) {
        C24750yX.A0G(str, 0);
        return ((CheckoutEventResponse) deserializerGson(null).A06(str, CheckoutEventResponse.class)).content.encryptionKey;
    }

    public final String getToJson(Object obj) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof AvailabilityResponse) && !(obj instanceof PaymentDetailsChangedEvent) && !(obj instanceof CheckoutShutdownRequest) && !(obj instanceof PaymentResponse)) {
            throw AnonymousClass001.A0P("Invalid message to convert to Json");
        }
        String strA09 = defaultGson.A09(obj, obj.getClass());
        C24750yX.A0C(strA09);
        return strA09;
    }

    public final PaymentRequest getToOffsitePaymentRequest(String str) {
        C24750yX.A0G(str, 0);
        Object objA06 = deserializerGson(null).A06(str, PaymentRequest.class);
        C24750yX.A0C(objA06);
        return (PaymentRequest) objA06;
    }
}
