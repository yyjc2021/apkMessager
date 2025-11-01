package com.facebook.cameracore.ardelivery.effectasyncassetfetcher;

import com.facebook.cameracore.ardelivery.listener.CancelableToken;
import p000X.OTU;

/* loaded from: classes9.dex */
public final class CancelableLoadToken implements CancelableToken {
    public final OTU loadToken;

    public CancelableLoadToken(OTU otu) {
        this.loadToken = otu;
    }

    @Override // com.facebook.cameracore.ardelivery.listener.CancelableToken
    public boolean cancel() {
        OTU otu = this.loadToken;
        if (otu != null) {
            return otu.cancel();
        }
        return false;
    }
}
