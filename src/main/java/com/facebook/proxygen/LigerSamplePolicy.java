package com.facebook.proxygen;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes4.dex */
public final class LigerSamplePolicy implements SamplePolicy {
    public static final double CERT_DATA_SAMPLE_RATE = 2.0E-4d;
    public static final long CERT_DATA_SAMPLE_WEIGHT = 5000;
    public static final Companion Companion = new Companion();
    public final int cellTowerWeight;
    public final boolean isCellTowerSampled;
    public final boolean isCertSampled;
    public final boolean isMhrFbcSampled;
    public final boolean isMhrSampled;
    public final int mhrFbcWeight;
    public final int mhrSampleWeight;
    public final boolean printTraceEvents;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LigerSamplePolicy(int i, int i2, int i3, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        this.mhrSampleWeight = i;
        if (i != 0) {
            z2 = Math.random() < 1.0d / ((double) i);
        }
        this.isMhrSampled = z2;
        this.cellTowerWeight = i2;
        if (i2 != 0) {
            z3 = Math.random() < 1.0d / ((double) i2);
        }
        this.isCellTowerSampled = z3;
        this.mhrFbcWeight = i3;
        if (i3 > 0) {
            z4 = Math.random() < 1.0d / ((double) i3);
        }
        this.isMhrFbcSampled = z4;
        this.isCertSampled = Math.random() < 2.0E-4d;
        this.printTraceEvents = z;
    }

    public final int getCellTowerWeight() {
        return this.cellTowerWeight;
    }

    public final int getMhrFbcWeight() {
        return this.mhrFbcWeight;
    }

    public final int getMhrSampleWeight() {
        return this.mhrSampleWeight;
    }

    public final boolean isCellTowerSampled() {
        return this.isCellTowerSampled;
    }

    public final boolean isCertSampled() {
        return this.isCertSampled;
    }

    public final boolean isMhrFbcSampled() {
        return this.isMhrFbcSampled;
    }

    public final boolean isMhrSampled() {
        return this.isMhrSampled;
    }

    @Override // com.facebook.proxygen.SamplePolicy
    public boolean isSampled() {
        return this.isMhrSampled || this.printTraceEvents || this.isCellTowerSampled || this.isMhrFbcSampled;
    }

    public final boolean shouldPrintTraceEvents() {
        return this.printTraceEvents;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
