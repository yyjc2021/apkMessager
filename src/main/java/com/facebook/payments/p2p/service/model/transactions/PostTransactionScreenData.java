package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class PostTransactionScreenData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(91);

    @JsonProperty("title")
    public String title = null;

    @JsonProperty("body")
    public String body = null;

    @JsonProperty("confirm_button_text")
    public String confirmButtonText = null;

    public PostTransactionScreenData() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.body);
        parcel.writeString(this.confirmButtonText);
    }
}
