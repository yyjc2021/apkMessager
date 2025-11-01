package com.facebook.rtcactivity.common;

import java.util.Map;
import java.util.Set;
import p000X.C18P;

/* loaded from: classes5.dex */
public final class StartResponseDetails {
    public final Map startResponseParams;
    public final Set supportedFeatures;

    public StartResponseDetails(Set set, Map map) {
        C18P.A1I(set, map);
        this.supportedFeatures = set;
        this.startResponseParams = map;
    }
}
