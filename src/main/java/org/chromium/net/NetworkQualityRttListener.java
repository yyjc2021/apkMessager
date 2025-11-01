package org.chromium.net;

import java.util.concurrent.Executor;
import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class NetworkQualityRttListener {
    public final Executor mExecutor;

    public NetworkQualityRttListener(Executor executor) {
        throw C0RU.createAndThrow();
    }

    public abstract Executor getExecutor();

    public abstract void onRttObservation(int i, long j, int i2);
}
