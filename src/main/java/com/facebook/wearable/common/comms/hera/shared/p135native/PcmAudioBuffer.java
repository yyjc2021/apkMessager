package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class PcmAudioBuffer {
    public final IManagedBufferPool.IManagedBuffer buffer;
    public final int numberOfChannels;
    public final int sampleRate;

    public PcmAudioBuffer(IManagedBufferPool.IManagedBuffer iManagedBuffer, int i, int i2) {
        C24750yX.A0G(iManagedBuffer, 1);
        this.buffer = iManagedBuffer;
        this.sampleRate = i;
        this.numberOfChannels = i2;
    }

    public final IManagedBufferPool.IManagedBuffer getBuffer() {
        return this.buffer;
    }

    public final int getNumberOfChannels() {
        return this.numberOfChannels;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }
}
