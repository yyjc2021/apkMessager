package com.facebook.realtime.requeststream;

import com.facebook.realtime.requeststream.api.StreamOptions;

/* loaded from: classes9.dex */
public class RSStreamOptions implements StreamOptions {
    public long A00;
    public String A01;
    public boolean A02;

    @Override // com.facebook.realtime.requeststream.api.StreamOptions
    public String getRequestLogContext() {
        return this.A01;
    }

    @Override // com.facebook.realtime.requeststream.api.StreamOptions
    public long getRetryBackoffInterval() {
        return this.A00;
    }

    @Override // com.facebook.realtime.requeststream.api.StreamOptions
    public boolean shouldDelegateRetryToProduct() {
        return false;
    }

    @Override // com.facebook.realtime.requeststream.api.StreamOptions
    public boolean shouldGenNewStreamIdPerRetry() {
        return this.A02;
    }
}
