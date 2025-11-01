package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class OffsiteJSONErrorTypeAdapter extends TypeAdapter {
    public static final Companion Companion = new Companion();
    public static final OffsiteJSONErrorTypeAdapter$Companion$errorTypeToken$1 errorTypeToken = new TypeToken<PaymentDataError>() { // from class: com.facebookpay.offsite.models.message.OffsiteJSONErrorTypeAdapter$Companion$errorTypeToken$1
    };
    public final Gson gson;

    public OffsiteJSONErrorTypeAdapter(Gson gson) {
        C24750yX.A0G(gson, 1);
        this.gson = gson;
    }

    public final Gson getGson() {
        return this.gson;
    }

    @Override // com.google.gson.TypeAdapter
    public PaymentDetailsUpdatedError read(JsonReader jsonReader) {
        C24750yX.A0G(jsonReader, 0);
        PaymentDetailsUpdatedError paymentDetailsUpdatedError = new PaymentDetailsUpdatedError();
        jsonReader.A0R();
        while (jsonReader.A0W()) {
            paymentDetailsUpdatedError.put(jsonReader.A0O(), this.gson.A04(errorTypeToken).read(jsonReader));
        }
        jsonReader.A0T();
        return paymentDetailsUpdatedError;
    }

    public void write(JsonWriter jsonWriter, PaymentDetailsUpdatedError paymentDetailsUpdatedError) {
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
