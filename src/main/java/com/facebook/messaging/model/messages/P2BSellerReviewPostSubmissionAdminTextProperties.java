package com.facebook.messaging.model.messages;

import android.os.Parcel;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A7A;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.ECE;
import p000X.InterfaceC36415HRq;

/* loaded from: classes5.dex */
public final class P2BSellerReviewPostSubmissionAdminTextProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new A7A(3);
    public final String A00;
    public final String A01;

    public P2BSellerReviewPostSubmissionAdminTextProperties(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return ECE.A00(37);
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("order_id", this.A01);
            jSONObjectA15.put("seller_review_xmat_edit_cta_text", this.A00);
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A05(P2BSellerReviewPostSubmissionAdminTextProperties.class, "Failed to serialize P2BSellerReviewPostSubmissionAdminTextProperties to Json", e);
            return jSONObjectA15;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
