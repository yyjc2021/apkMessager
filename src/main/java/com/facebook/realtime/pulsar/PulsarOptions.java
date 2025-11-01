package com.facebook.realtime.pulsar;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C1CO;

/* loaded from: classes7.dex */
public final class PulsarOptions {
    public final long amendmentIntervalSec;
    public final long amendmentPayloadSizeBytes;
    public final long concurrency;
    public final boolean continueWhenAppBackgrounded;
    public final boolean continueWhenPayloadLost;
    public final long numAmendment;
    public final long numPayloadExpected;
    public final long payloadIntervalSec;
    public final long payloadSize;
    public final String publishModeStr;
    public final String timeSpanModeStr;

    public PulsarOptions() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        this.numPayloadExpected = mobileConfigUnsafeContext.AxI(36594607421589905L);
        this.payloadIntervalSec = mobileConfigUnsafeContext.AxI(36594607421655442L);
        this.payloadSize = mobileConfigUnsafeContext.AxI(36594607421720979L);
        this.timeSpanModeStr = mobileConfigUnsafeContext.BGD(36876082398626513L);
        this.publishModeStr = mobileConfigUnsafeContext.BGD(36876082398495439L);
        this.concurrency = 1L;
        this.numAmendment = mobileConfigUnsafeContext.AxI(36594607423228310L);
        this.amendmentIntervalSec = mobileConfigUnsafeContext.AxI(36594607423162773L);
        this.amendmentPayloadSizeBytes = mobileConfigUnsafeContext.AxI(36594607425718679L);
        this.continueWhenAppBackgrounded = mobileConfigUnsafeContext.Ac4(36313132447505192L);
        this.continueWhenPayloadLost = mobileConfigUnsafeContext.Ac4(36313132447898411L);
    }

    public final long getAmendmentIntervalSec() {
        return this.amendmentIntervalSec;
    }

    public final long getAmendmentPayloadSizeBytes() {
        return this.amendmentPayloadSizeBytes;
    }

    public final long getConcurrency() {
        return 1L;
    }

    public final boolean getContinueWhenAppBackgrounded() {
        return this.continueWhenAppBackgrounded;
    }

    public final boolean getContinueWhenPayloadLost() {
        return this.continueWhenPayloadLost;
    }

    public final long getNumAmendment() {
        return this.numAmendment;
    }

    public final long getNumPayloadExpected() {
        return this.numPayloadExpected;
    }

    public final long getPayloadIntervalSec() {
        return this.payloadIntervalSec;
    }

    public final long getPayloadSize() {
        return this.payloadSize;
    }

    public final String getPublishModeStr() {
        return this.publishModeStr;
    }

    public final String getTimeSpanModeStr() {
        return this.timeSpanModeStr;
    }
}
