package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class AvailableMessageContent {

    @SerializedName("availability")
    public final String availability;

    public AvailableMessageContent(String str) {
        C24750yX.A0G(str, 1);
        this.availability = str;
    }

    public final String getAvailability() {
        return this.availability;
    }
}
