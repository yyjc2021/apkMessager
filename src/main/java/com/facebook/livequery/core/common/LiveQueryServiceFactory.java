package com.facebook.livequery.core.common;

import p000X.AbstractC272018e;
import p000X.C1Ae;

/* loaded from: classes3.dex */
public final class LiveQueryServiceFactory {
    public final C1Ae kinjector;

    public LiveQueryServiceFactory(C1Ae c1Ae) {
        this.kinjector = c1Ae;
    }

    public final LiveQueryService build() {
        return (LiveQueryService) AbstractC272018e.A09(this.kinjector.A00.A00, 49549);
    }
}
