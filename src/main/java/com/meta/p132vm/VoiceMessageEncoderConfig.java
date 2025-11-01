package com.meta.p132vm;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes10.dex */
public final class VoiceMessageEncoderConfig {
    public final int applicationType;
    public final int bitrateBps;
    public final int complexity;
    public final boolean enableDtx;
    public final boolean enableVbr;
    public final int maxBandwidth;
    public final int opusRepacketizerMaxFrameDurationMs;
    public final int signalType;

    public VoiceMessageEncoderConfig(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, int i6) {
        this.bitrateBps = i;
        this.applicationType = i2;
        this.complexity = i3;
        this.enableDtx = z;
        this.enableVbr = z2;
        this.maxBandwidth = i4;
        this.signalType = i5;
        this.opusRepacketizerMaxFrameDurationMs = i6;
    }

    public int getApplicationType() {
        return this.applicationType;
    }

    public int getBitrateBps() {
        return this.bitrateBps;
    }

    public int getComplexity() {
        return this.complexity;
    }

    public boolean getEnableDtx() {
        return this.enableDtx;
    }

    public boolean getEnableVbr() {
        return this.enableVbr;
    }

    public int getMaxBandwidth() {
        return this.maxBandwidth;
    }

    public int getOpusRepacketizerMaxFrameDurationMs() {
        return this.opusRepacketizerMaxFrameDurationMs;
    }

    public int getSignalType() {
        return this.signalType;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceMessageEncoderConfig{bitrateBps=");
        sbA0k.append(this.bitrateBps);
        sbA0k.append(",applicationType=");
        sbA0k.append(this.applicationType);
        sbA0k.append(",complexity=");
        sbA0k.append(this.complexity);
        sbA0k.append(",enableDtx=");
        sbA0k.append(this.enableDtx);
        sbA0k.append(",enableVbr=");
        sbA0k.append(this.enableVbr);
        sbA0k.append(",maxBandwidth=");
        sbA0k.append(this.maxBandwidth);
        sbA0k.append(",signalType=");
        sbA0k.append(this.signalType);
        sbA0k.append(",opusRepacketizerMaxFrameDurationMs=");
        sbA0k.append(this.opusRepacketizerMaxFrameDurationMs);
        return C18O.A0n(sbA0k);
    }
}
