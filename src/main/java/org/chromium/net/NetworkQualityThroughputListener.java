package org.chromium.net;

import java.util.concurrent.Executor;
import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class NetworkQualityThroughputListener {
    public final Executor mExecutor;

    public NetworkQualityThroughputListener(Executor executor) {
        throw C0RU.createAndThrow();
    }

    public abstract Executor getExecutor();

    public abstract void onThroughputObservation(int i, long j, int i2);
}
