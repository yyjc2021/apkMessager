package com.facebook.graphqlrealtimeservice.interfaces;

import p000X.C24750yX;
import p000X.C48224MwM;

/* loaded from: classes9.dex */
public final class StreamStatus {
    public static final C48224MwM Companion = new C48224MwM();
    public final String code;
    public final String type;

    public StreamStatus(String str, String str2) {
        this.code = str;
        this.type = str2;
    }

    public static final StreamStatus init(String str, String str2) {
        C24750yX.A0I(str, str2);
        return new StreamStatus(str, str2);
    }
}
