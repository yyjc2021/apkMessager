package com.facebook.messaging.model.messages;

import android.os.Parcel;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A7A;
import p000X.AnonymousClass001;
import p000X.ECE;
import p000X.InterfaceC36415HRq;

/* loaded from: classes5.dex */
public final class PaymentsSupportCaseProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new A7A(4);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public PaymentsSupportCaseProperties(Boolean bool, String str, String str2, String str3, String str4) {
        this.A04 = bool != null ? bool.booleanValue() : false;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A00 = str4;
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return ECE.A00(44);
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("is_enabled", this.A04);
            jSONObjectA15.put("order_id", this.A01);
            jSONObjectA15.put("order_item_id", this.A02);
            jSONObjectA15.put("text", this.A03);
            jSONObjectA15.put("link_text", this.A00);
        } catch (JSONException unused) {
        }
        return jSONObjectA15;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(Boolean.toString(this.A04));
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
    }
}
