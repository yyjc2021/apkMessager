package com.facebook.webrtc.exceptions;

import p000X.C33485FqO;

/* loaded from: classes7.dex */
public final class ServerResponseException extends RuntimeException {
    public static final C33485FqO Companion = new C33485FqO();
    public static final String MESSAGE = "Multiway Server returned a non-OK response to your request";
    public final int statusCode;

    public ServerResponseException(int i) {
        super(MESSAGE);
        this.statusCode = i;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public ServerResponseException(int i, Throwable th) {
        super(MESSAGE, th);
        this.statusCode = i;
    }
}
