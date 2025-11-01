package com.facebook.browser.lite.extensions.mfa.base;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class MfaError {

    @SerializedName("message")
    public final String message;

    @SerializedName("name")
    public final String name;

    public MfaError(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.name = str;
        this.message = str2;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ MfaError(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "NotAllowedError" : str, (i & 2) != 0 ? null : str2);
    }

    public MfaError() {
        this("NotAllowedError", null);
    }
}
