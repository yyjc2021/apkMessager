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
public final class OffsitePaymentDetailsUpdatedResponseTypeAdapter extends TypeAdapter {
    public final Gson deserializerGson;
    public final TypeAdapter errorAdapter;
    public final String fulfillmentType;
    public final Gson gson;
    public final TypeAdapter messageTypeAdapter;
    public final TypeAdapter msgIdAdapter;
    public final TypeAdapter sourceMessageIdAdapter;
    public final TypeAdapter timestampAdapter;
    public static final Companion Companion = new Companion();
    public static final C0387xc1ca9fe1 msgIdTypeToken = new TypeToken<String>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsUpdatedResponseTypeAdapter$Companion$msgIdTypeToken$1
    };
    public static final C0389xb800b687 timestampTypeToken = new TypeToken<Long>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsUpdatedResponseTypeAdapter$Companion$timestampTypeToken$1
    };
    public static final C0388xc8976096 sourceMessageIdTypeToken = new TypeToken<String>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsUpdatedResponseTypeAdapter$Companion$sourceMessageIdTypeToken$1
    };
    public static final C0386x1b2c0f36 messageTypeToken = new TypeToken<String>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsUpdatedResponseTypeAdapter$Companion$messageTypeToken$1
    };
    public static final C0385xe311f2d5 errorTypeToken = new TypeToken<PaymentError>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsUpdatedResponseTypeAdapter$Companion$errorTypeToken$1
    };

    public OffsitePaymentDetailsUpdatedResponseTypeAdapter(Gson gson, String str) {
        C24750yX.A0G(gson, 1);
        this.gson = gson;
        this.fulfillmentType = str;
        this.msgIdAdapter = gson.A04(msgIdTypeToken);
        this.timestampAdapter = gson.A04(timestampTypeToken);
        this.sourceMessageIdAdapter = gson.A04(sourceMessageIdTypeToken);
        this.messageTypeAdapter = gson.A04(messageTypeToken);
        this.errorAdapter = gson.A04(errorTypeToken);
        QQB qqb = new QQB();
        qqb.A06 = true;
        qqb.A01(new OffsitePaymentDetailsTypeAdapterFactory(str));
        this.deserializerGson = qqb.A00();
    }

    public final String getFulfillmentType() {
        return this.fulfillmentType;
    }

    public final Gson getGson() {
        return this.gson;
    }

    @Override // com.google.gson.TypeAdapter
    public PaymentDetailsUpdatedResponse read(JsonReader jsonReader) {
        C24750yX.A0G(jsonReader, 0);
        JsonObject jsonObject = (JsonObject) Gson.A01(this.gson, new TypeToken(JsonObject.class), jsonReader);
        JsonElement jsonElement = jsonObject.get("id");
        Object objFromJsonTree = jsonElement != null ? this.msgIdAdapter.fromJsonTree(jsonElement) : null;
        JsonElement jsonElement2 = jsonObject.get("timestamp");
        long jA07 = jsonElement2 != null ? AnonymousClass001.A07(this.timestampAdapter.fromJsonTree(jsonElement2)) : 0L;
        JsonElement jsonElement3 = jsonObject.get("sourceMessageId");
        Object objFromJsonTree2 = jsonElement3 != null ? this.sourceMessageIdAdapter.fromJsonTree(jsonElement3) : null;
        JsonElement jsonElement4 = jsonObject.get("content");
        Object objA05 = jsonElement4 != null ? this.deserializerGson.A05(jsonElement4, PaymentDetailsUpdate.class) : null;
        String str = "type";
        JsonElement jsonElement5 = jsonObject.get("type");
        Object objFromJsonTree3 = jsonElement5 != null ? this.messageTypeAdapter.fromJsonTree(jsonElement5) : null;
        JsonElement jsonElement6 = jsonObject.get("error");
        Object objFromJsonTree4 = jsonElement6 != null ? this.errorAdapter.fromJsonTree(jsonElement6) : null;
        if (objFromJsonTree == null) {
            str = "msgId";
        } else {
            String str2 = (String) objFromJsonTree;
            PaymentDetailsUpdate paymentDetailsUpdate = (PaymentDetailsUpdate) objA05;
            String str3 = (String) objFromJsonTree2;
            if (objFromJsonTree3 != null) {
                return new PaymentDetailsUpdatedResponse(str2, paymentDetailsUpdate, jA07, str3, (String) objFromJsonTree3, (PaymentError) objFromJsonTree4);
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void write(JsonWriter jsonWriter, PaymentDetailsUpdatedResponse paymentDetailsUpdatedResponse) {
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
