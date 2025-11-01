package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C3DI;

/* loaded from: classes2.dex */
public class DGWConnectSchedulerConfig {
    public final int additionalBackgroundDelayBackOffMode;
    public final int additionalBackgroundDelayFastMode;
    public final int additionalDelayPerTryFastMode;
    public final int initialReachableDelayBackOffMode;
    public final int initialUnreachableDelayBackOffMode;
    public final int initialUnreachableDelayFastMode;
    public final int maxDelayBackOffMode;
    public final int numberOfFastModeRetries;
    public final boolean randomizeFactorBackOffModeEnabled;
    public final int triesOffsetBackOffMode;

    public DGWConnectSchedulerConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, int i9) {
        this.numberOfFastModeRetries = i;
        this.initialUnreachableDelayFastMode = i2;
        this.additionalBackgroundDelayFastMode = i3;
        this.additionalDelayPerTryFastMode = i4;
        this.initialReachableDelayBackOffMode = i5;
        this.initialUnreachableDelayBackOffMode = i6;
        this.additionalBackgroundDelayBackOffMode = i7;
        this.maxDelayBackOffMode = i8;
        this.randomizeFactorBackOffModeEnabled = z;
        this.triesOffsetBackOffMode = i9;
    }

    public static C3DI newBuilder() {
        return new C3DI();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{numberOfFastModeRetries: ");
        sbA0k.append(this.numberOfFastModeRetries);
        sbA0k.append(", initialUnreachableDelayFastMode: ");
        sbA0k.append(this.initialUnreachableDelayFastMode);
        sbA0k.append(", additionalBackgroundDelayFastMode: ");
        sbA0k.append(this.additionalBackgroundDelayFastMode);
        sbA0k.append(", additionalDelayPerTryFastMode: ");
        sbA0k.append(this.additionalDelayPerTryFastMode);
        sbA0k.append(", initialReachableDelayBackOffMode: ");
        sbA0k.append(this.initialReachableDelayBackOffMode);
        sbA0k.append(", initialUnreachableDelayBackOffMode: ");
        sbA0k.append(this.initialUnreachableDelayBackOffMode);
        sbA0k.append(", additionalBackgroundDelayBackOffMode: ");
        sbA0k.append(this.additionalBackgroundDelayBackOffMode);
        sbA0k.append(", maxDelayBackOffMode: ");
        sbA0k.append(this.maxDelayBackOffMode);
        sbA0k.append(", randomizeFactorBackOffModeEnabled: ");
        sbA0k.append(this.randomizeFactorBackOffModeEnabled);
        sbA0k.append(", triesOffsetBackOffMode: ");
        sbA0k.append(this.triesOffsetBackOffMode);
        return C18O.A0n(sbA0k);
    }
}
