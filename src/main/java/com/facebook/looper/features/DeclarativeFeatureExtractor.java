package com.facebook.looper.features;

import p000X.C06A;
import p000X.C0RU;
import p000X.InterfaceC12750aj;

/* loaded from: classes7.dex */
public abstract class DeclarativeFeatureExtractor implements FeatureExtractor {
    public final C06A mBoolFeatures;
    public final C06A mFloatFeatures;
    public final C06A mIntFeatures;
    public final C06A mIntSingleCategoricalFeatures;

    public DeclarativeFeatureExtractor() {
        throw C0RU.createAndThrow();
    }

    private long[] convertLongArrToPrimitiveArr(Long[] lArr) {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract boolean getBool(long j);

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long[] getBoolIds();

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract double getFloat(long j);

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long[] getFloatIds();

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long getId();

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long getInt(long j);

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long[] getIntIds();

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long getIntSingleCategorical(long j);

    @Override // com.facebook.looper.features.FeatureExtractor
    public abstract long[] getIntSingleCategoricalIds();

    public abstract void registerBoolFeature(long j);

    public abstract void registerBoolFeature(long j, InterfaceC12750aj interfaceC12750aj);

    public abstract void registerFloatFeature(long j);

    public abstract void registerFloatFeature(long j, InterfaceC12750aj interfaceC12750aj);

    public abstract void registerIntFeature(long j);

    public abstract void registerIntFeature(long j, InterfaceC12750aj interfaceC12750aj);

    public abstract void registerIntSingleCategoricalFeature(long j);

    public abstract void registerIntSingleCategoricalFeature(long j, InterfaceC12750aj interfaceC12750aj);
}
