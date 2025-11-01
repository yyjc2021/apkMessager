package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class CollectionName {
    public final HybridData mHybridData;

    public final class Builder {
        public final HybridData mHybridData;

        static {
            C20050pB.loadLibrary("omnistore");
        }

        public Builder(HybridData hybridData) {
            this.mHybridData = hybridData;
        }

        private native void addDeviceIdNative();

        private native void addSegmentNative(String str);

        public Builder addDeviceId() {
            addDeviceIdNative();
            return this;
        }

        public Builder addSegment(String str) {
            addSegmentNative(str);
            return this;
        }

        public native CollectionName build();
    }

    static {
        C20050pB.loadLibrary("omnistore");
    }

    public CollectionName(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CollectionName)) {
            return false;
        }
        return this == obj || equalsNative((CollectionName) obj);
    }

    public native boolean equalsNative(CollectionName collectionName);

    public native String getLabel();

    public native QueueIdentifier getQueueIdentifier();

    public int hashCode() {
        return toString().hashCode();
    }

    public native String toString();
}
