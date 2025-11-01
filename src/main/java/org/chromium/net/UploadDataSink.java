package org.chromium.net;

import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class UploadDataSink {
    public UploadDataSink() {
        throw C0RU.createAndThrow();
    }

    public abstract void onReadError(Exception exc);

    public abstract void onReadSucceeded(boolean z);

    public abstract void onRewindError(Exception exc);

    public abstract void onRewindSucceeded();
}
