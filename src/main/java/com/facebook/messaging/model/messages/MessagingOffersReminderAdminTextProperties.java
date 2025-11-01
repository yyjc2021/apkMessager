package com.facebook.messaging.model.messages;

import android.os.Parcel;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A7A;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.InterfaceC36415HRq;

/* loaded from: classes5.dex */
public final class MessagingOffersReminderAdminTextProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new A7A(1);
    public final String A00;
    public final String A01;

    public MessagingOffersReminderAdminTextProperties(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return "MESSAGING_OFFERS_REMINDER";
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("offer_id", this.A01);
            jSONObjectA15.put("cta_text", this.A00);
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A05(MessagingOffersReminderAdminTextProperties.class, "Failed to serialize MessagingOffersReminderAdminTextProperties to Json", e);
            return jSONObjectA15;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
