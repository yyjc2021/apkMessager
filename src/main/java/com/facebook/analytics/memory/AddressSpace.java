package com.facebook.analytics.memory;

import p000X.C18960nH;
import p000X.C20050pB;

/* loaded from: classes.dex */
public final class AddressSpace {
    public static final AddressSpace INSTANCE = new AddressSpace();
    public static volatile boolean initialized;

    public static final native int nativeGetLargestAddressSpaceChunkKb();

    public static final int getLargestChunkKb() {
        try {
            if (initialized) {
                return nativeGetLargestAddressSpaceChunkKb();
            }
            if (!C20050pB.A09()) {
                return -1;
            }
            C20050pB.loadLibrary("addressspace");
            initialized = true;
            return nativeGetLargestAddressSpaceChunkKb();
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A0H("AddressSpace", "Error querying address space", e);
            return -1;
        }
    }
}
