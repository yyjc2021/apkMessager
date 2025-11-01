package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.QQB;

/* loaded from: classes10.dex */
public final class OffsitePaymentRequestTypeAdapter extends TypeAdapter {
    public final Gson gson;
    public final TypeAdapter paymentConfigurationAdapter;
    public final TypeAdapter paymentOptionsAdapter;
    public static final Companion Companion = new Companion();
    public static final C0391x3515d64e paymentOptionsTypeToken = new TypeToken<PaymentOptions>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentRequestTypeAdapter$Companion$paymentOptionsTypeToken$1
    };
    public static final C0390x939f68f6 paymentConfigurationTypeToken = new TypeToken<PaymentConfiguration>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentRequestTypeAdapter$Companion$paymentConfigurationTypeToken$1
    };

    public OffsitePaymentRequestTypeAdapter(Gson gson) {
        C24750yX.A0G(gson, 1);
        this.gson = gson;
        this.paymentOptionsAdapter = gson.A04(paymentOptionsTypeToken);
        this.paymentConfigurationAdapter = gson.A04(paymentConfigurationTypeToken);
    }

    public final Gson getGson() {
        return this.gson;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0066 A[PHI: r6
      0x0066: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v2 java.lang.String), (r6v2 java.lang.String) binds: [B:32:0x0038, B:34:0x0050, B:36:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PaymentRequestContent read(JsonReader jsonReader) {
        Object objA05;
        C24750yX.A0G(jsonReader, 0);
        JsonObject jsonObject = (JsonObject) Gson.A01(this.gson, new TypeToken(JsonObject.class), jsonReader);
        String str = "paymentOptions";
        JsonElement jsonElement = jsonObject.get("paymentOptions");
        Object objFromJsonTree = jsonElement != null ? this.paymentOptionsAdapter.fromJsonTree(jsonElement) : null;
        JsonElement jsonElement2 = jsonObject.get("paymentConfiguration");
        Object objFromJsonTree2 = jsonElement2 != null ? this.paymentConfigurationAdapter.fromJsonTree(jsonElement2) : null;
        QQB qqb = new QQB();
        qqb.A06 = true;
        if (objFromJsonTree != null) {
            PaymentOptions paymentOptions = (PaymentOptions) objFromJsonTree;
            qqb.A01(new OffsitePaymentDetailsTypeAdapterFactory(paymentOptions.fulfillmentType));
            Gson gsonA00 = qqb.A00();
            str = "paymentDetails";
            JsonElement jsonElement3 = jsonObject.get("paymentDetails");
            if (jsonElement3 == null || (objA05 = gsonA00.A05(jsonElement3, PaymentDetails.class)) == null) {
                C24750yX.A0O(str);
            } else {
                PaymentDetails paymentDetails = (PaymentDetails) objA05;
                if (objFromJsonTree2 != null) {
                    return new PaymentRequestContent(paymentDetails, paymentOptions, (PaymentConfiguration) objFromJsonTree2);
                }
                C24750yX.A0O("paymentConfiguration");
            }
        }
        throw C0RU.createAndThrow();
    }

    public void write(JsonWriter jsonWriter, PaymentRequestContent paymentRequestContent) {
        throw AnonymousClass001.A0q("Use default gson builders to create JSON strings from Kotlin objects");
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) {
        throw AnonymousClass001.A0q("Use default gson builders to create JSON strings from Kotlin objects");
    }
}
