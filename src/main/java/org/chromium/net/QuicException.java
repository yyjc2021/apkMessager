package org.chromium.net;

import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class QuicException extends NetworkException {
    public QuicException(String str, Throwable th) {
        throw C0RU.createAndThrow();
    }

    public abstract int getQuicDetailedErrorCode();
}
