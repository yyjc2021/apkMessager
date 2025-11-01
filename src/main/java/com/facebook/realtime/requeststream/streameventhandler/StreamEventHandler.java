package com.facebook.realtime.requeststream.streameventhandler;

import p000X.N9A;

/* loaded from: classes9.dex */
public interface StreamEventHandler {
    public static final N9A Companion = N9A.A00;

    void onData(byte[] bArr);

    void onFlowStatus(int i);

    void onLog(String str);

    void onTermination(int i, String str, boolean z);
}
