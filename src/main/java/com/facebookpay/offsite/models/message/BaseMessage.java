package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C18P;

/* loaded from: classes9.dex */
public final class BaseMessage {

    @SerializedName("type")
    public final String messageType;

    @SerializedName("id")
    public final String msgId;

    public BaseMessage(String str, String str2) {
        C18P.A1I(str, str2);
        this.msgId = str;
        this.messageType = str2;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final String getMsgId() {
        return this.msgId;
    }
}
