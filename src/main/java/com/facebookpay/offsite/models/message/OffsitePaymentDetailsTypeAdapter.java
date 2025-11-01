package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class OffsitePaymentDetailsTypeAdapter extends TypeAdapter {
    public final String fulfillmentType;
    public final Gson gson;
    public final TypeAdapter pickupInfoAdapter;
    public final TypeAdapter priceItemAdapter;
    public final TypeAdapter priceItemListAdapter;
    public final TypeAdapter promoCodeListAdapter;
    public final TypeAdapter redactedBillingAddressAdapter;
    public final TypeAdapter redactedShippingAddressAdapter;
    public final TypeAdapter shippingOptionsListAdapter;
    public final TypeAdapter summaryListAdapter;
    public static final Companion Companion = new Companion();
    public static final OffsitePaymentDetailsTypeAdapter$Companion$priceItemTypeToken$1 priceItemTypeToken = new TypeToken<PaymentItem>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$priceItemTypeToken$1
    };
    public static final C0381xe7d0604b priceItemListTypeToken = new TypeToken<ArrayList<PaymentItem>>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$priceItemListTypeToken$1
    };
    public static final C0384xf246808e summaryItemListTypeToken = new TypeToken<ArrayList<SummaryPaymentItem>>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$summaryItemListTypeToken$1
    };
    public static final C0383x5e2959f7 shippingOptionsListTypeToken = new TypeToken<ArrayList<PaymentShippingOption>>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$shippingOptionsListTypeToken$1
    };
    public static final C0380x5f3224e7 fulfillmentTypeToken = new TypeToken<PaymentFulfillmentOption>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$fulfillmentTypeToken$1
    };
    public static final C0379x3082848b fulfillmentPickupTypeToken = new TypeToken<PaymentPickupOption>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$fulfillmentPickupTypeToken$1
    };
    public static final C0382x932e34ab promoCodeListTypeToken = new TypeToken<ArrayList<PaymentOffer>>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$promoCodeListTypeToken$1
    };
    public static final OffsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1 addressTypeToken = new TypeToken<W3CShippingAddress>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1
    };
    public static final OffsitePaymentDetailsTypeAdapter$Companion$pickupInfoTypeToken$1 pickupInfoTypeToken = new TypeToken<PaymentPickupInfo>() { // from class: com.facebookpay.offsite.models.message.OffsitePaymentDetailsTypeAdapter$Companion$pickupInfoTypeToken$1
    };

    public OffsitePaymentDetailsTypeAdapter(Gson gson, String str) {
        C24750yX.A0G(gson, 1);
        this.gson = gson;
        this.fulfillmentType = str;
        this.priceItemAdapter = gson.A04(priceItemTypeToken);
        this.priceItemListAdapter = gson.A04(priceItemListTypeToken);
        this.summaryListAdapter = gson.A04(summaryItemListTypeToken);
        this.shippingOptionsListAdapter = gson.A04(shippingOptionsListTypeToken);
        this.promoCodeListAdapter = gson.A04(promoCodeListTypeToken);
        OffsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1 offsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1 = addressTypeToken;
        this.redactedShippingAddressAdapter = gson.A04(offsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1);
        this.redactedBillingAddressAdapter = gson.A04(offsitePaymentDetailsTypeAdapter$Companion$addressTypeToken$1);
        this.pickupInfoAdapter = gson.A04(pickupInfoTypeToken);
    }

    private final ArrayList parseFulfillmentOptionsList(JsonArray jsonArray, String str) {
        Gson gson;
        TypeToken typeToken;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str != null) {
            if (str.equals("PICKUP")) {
                gson = this.gson;
                typeToken = fulfillmentPickupTypeToken;
            } else {
                if (!str.equals("SHIPPING")) {
                    throw C18O.A0W("Invalid fulfillment type: ", str);
                }
                gson = this.gson;
                typeToken = fulfillmentTypeToken;
            }
            TypeAdapter typeAdapterA04 = gson.A04(typeToken);
            Iterator it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(typeAdapterA04.fromJsonTree((JsonElement) it.next()));
            }
        }
        return arrayListA0t;
    }

    public final Gson getGson() {
        return this.gson;
    }

    @Override // com.google.gson.TypeAdapter
    public PaymentDetails read(JsonReader jsonReader) {
        Object objA19 = AbstractC44812L6r.A19(jsonReader);
        Object objA0t = AnonymousClass001.A0t();
        Object objA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JsonObject jsonObject = (JsonObject) Gson.A01(this.gson, new TypeToken(JsonObject.class), jsonReader);
        JsonArray asJsonArray = jsonObject.getAsJsonArray("fulfillmentOptions");
        if (asJsonArray != null) {
            arrayListA0t = parseFulfillmentOptionsList(asJsonArray, this.fulfillmentType);
        }
        JsonElement jsonElement = jsonObject.get("total");
        Object objFromJsonTree = jsonElement != null ? this.priceItemAdapter.fromJsonTree(jsonElement) : null;
        JsonElement jsonElement2 = jsonObject.get("displayItems");
        if (jsonElement2 != null) {
            objA19 = this.priceItemListAdapter.fromJsonTree(jsonElement2);
        }
        JsonElement jsonElement3 = jsonObject.get("summaryItems");
        if (jsonElement3 != null) {
            objA0t = this.summaryListAdapter.fromJsonTree(jsonElement3);
        }
        JsonElement jsonElement4 = jsonObject.get("shippingOptions");
        if (jsonElement4 != null) {
            objA0t2 = this.shippingOptionsListAdapter.fromJsonTree(jsonElement4);
        }
        JsonElement jsonElement5 = jsonObject.get("shippingOptionId");
        String asString = jsonElement5 != null ? jsonElement5.getAsString() : null;
        JsonElement jsonElement6 = jsonObject.get("fulfillmentOptionId");
        String asString2 = jsonElement6 != null ? jsonElement6.getAsString() : null;
        JsonElement jsonElement7 = jsonObject.get("shippingAddress");
        Object objFromJsonTree2 = jsonElement7 != null ? this.redactedShippingAddressAdapter.fromJsonTree(jsonElement7) : null;
        JsonElement jsonElement8 = jsonObject.get("billingAddress");
        Object objFromJsonTree3 = jsonElement8 != null ? this.redactedBillingAddressAdapter.fromJsonTree(jsonElement8) : null;
        JsonElement jsonElement9 = jsonObject.get("offers");
        Object objFromJsonTree4 = jsonElement9 != null ? this.promoCodeListAdapter.fromJsonTree(jsonElement9) : null;
        JsonElement jsonElement10 = jsonObject.get("pickupInfo");
        Object objFromJsonTree5 = jsonElement10 != null ? this.pickupInfoAdapter.fromJsonTree(jsonElement10) : null;
        if (objFromJsonTree != null) {
            return new PaymentDetails((PaymentItem) objFromJsonTree, (ArrayList) objA19, (ArrayList) objA0t, (ArrayList) objA0t2, arrayListA0t, asString, asString2, (W3CShippingAddress) objFromJsonTree2, (W3CShippingAddress) objFromJsonTree3, (List) objFromJsonTree4, (PaymentPickupInfo) objFromJsonTree5, null, null);
        }
        C24750yX.A0O("total");
        throw C0RU.createAndThrow();
    }

    public void write(JsonWriter jsonWriter, PaymentDetails paymentDetails) {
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
