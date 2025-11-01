package com.mapbox.mapboxsdk.style.sources;

import com.mapbox.mapboxsdk.LibraryLoader;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public abstract class Source {
    public static final String TAG = "Mbgl-Source";
    public boolean detached;
    public long nativePtr;

    static {
        LibraryLoader.load();
    }

    public Source(long j) {
        AbstractC50865Og0.A1E();
        this.nativePtr = j;
    }

    public void checkThread() {
        AbstractC50865Og0.A1E();
    }

    public String getAttribution() {
        AbstractC50865Og0.A1E();
        return nativeGetAttribution();
    }

    public String getId() {
        AbstractC50865Og0.A1E();
        return nativeGetId();
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public native String nativeGetAttribution();

    public native String nativeGetId();

    public void setDetached() {
        this.detached = true;
    }

    public Source() {
        AbstractC50865Og0.A1E();
    }
}
