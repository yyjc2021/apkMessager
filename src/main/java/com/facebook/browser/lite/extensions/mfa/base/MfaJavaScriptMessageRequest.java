package com.facebook.browser.lite.extensions.mfa.base;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC165637oT;

/* loaded from: classes9.dex */
public final class MfaJavaScriptMessageRequest {

    @SerializedName("content")
    public final String content;

    /* renamed from: id */
    @SerializedName("id")
    public final String f3500id;

    @SerializedName("timestamp")
    public final long timestamp;

    @SerializedName("type")
    public final String type;

    public MfaJavaScriptMessageRequest(String str, String str2, long j, String str3) {
        AbstractC165637oT.A11(1, str, str2, str3);
        this.f3500id = str;
        this.type = str2;
        this.timestamp = j;
        this.content = str3;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.f3500id;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }
}
