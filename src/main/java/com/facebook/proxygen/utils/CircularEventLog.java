package com.facebook.proxygen.utils;

import com.facebook.proxygen.EventBase;

/* loaded from: classes2.dex */
public class CircularEventLog {
    public EventBase mEventBase;
    public boolean mInitialized;
    public final int mRingSize;
    public final int mSparseSize;

    public CircularEventLog(EventBase eventBase, int i) {
        this(eventBase, i, 0);
    }

    private native InflightRequestResponseInfo[] getInflightRequestResponseInfos(EventBase eventBase);

    private native String[] getLogLines(EventBase eventBase);

    private native void init(EventBase eventBase, boolean z, int i, int i2);

    private native void markAdhocEvent(EventBase eventBase, String str);

    public InflightRequestResponseInfo[] getInflightRequestResponseInfos() {
        Preconditions.checkState(this.mInitialized, "CircularEventLog was not initialized");
        return getInflightRequestResponseInfos(this.mEventBase);
    }

    public String[] getLogLines() {
        Preconditions.checkState(this.mInitialized, "CircularEventLog was not initialized");
        return getLogLines(this.mEventBase);
    }

    public void init() {
        init(this.mEventBase, true, this.mRingSize, this.mSparseSize);
        this.mInitialized = true;
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public void markAdhocEvent(String str) {
        Preconditions.checkState(this.mInitialized, "CircularEventLog was not initialized");
        markAdhocEvent(this.mEventBase, str);
    }

    public void nonBlockingInit() {
        init(this.mEventBase, false, this.mRingSize, this.mSparseSize);
        this.mInitialized = true;
    }

    public CircularEventLog(EventBase eventBase, int i, int i2) {
        this.mEventBase = eventBase;
        this.mRingSize = i;
        this.mSparseSize = i2;
    }
}
