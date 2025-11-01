package com.facebook.proxygen;

import p000X.C24750yX;
import p000X.C38P;

/* loaded from: classes2.dex */
public final class HttpNetworkException extends C38P {
    public final HTTPRequestError requestError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpNetworkException(HTTPRequestError hTTPRequestError) {
        super(hTTPRequestError.mErrMsg);
        C24750yX.A0G(hTTPRequestError, 1);
        this.requestError = hTTPRequestError;
    }

    public final HTTPRequestError getRequestError() {
        return this.requestError;
    }
}
