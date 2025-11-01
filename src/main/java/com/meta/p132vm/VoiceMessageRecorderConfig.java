package com.meta.p132vm;

import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class VoiceMessageRecorderConfig {
    public final int agcEffectMode;
    public final VoiceMessageEncoderConfig encoderConfig;
    public final int nsEffectMode;
    public final boolean opusRecorderAutomosEnabled;
    public final String opusRecorderAutomosModelPath;
    public final boolean opusRecorderMlNsEnabled;
    public final int opusRecorderMlNsIntensity;
    public final String opusRecorderMlNsModelPath;
    public final int source;

    public VoiceMessageRecorderConfig(VoiceMessageEncoderConfig voiceMessageEncoderConfig, int i, int i2, int i3, boolean z, String str, int i4, boolean z2, String str2) {
        this.encoderConfig = voiceMessageEncoderConfig;
        this.source = i;
        this.agcEffectMode = i2;
        this.nsEffectMode = i3;
        this.opusRecorderMlNsEnabled = z;
        this.opusRecorderMlNsModelPath = str;
        this.opusRecorderMlNsIntensity = i4;
        this.opusRecorderAutomosEnabled = z2;
        this.opusRecorderAutomosModelPath = str2;
    }

    public int getAgcEffectMode() {
        return this.agcEffectMode;
    }

    public VoiceMessageEncoderConfig getEncoderConfig() {
        return this.encoderConfig;
    }

    public int getNsEffectMode() {
        return this.nsEffectMode;
    }

    public boolean getOpusRecorderAutomosEnabled() {
        return this.opusRecorderAutomosEnabled;
    }

    public String getOpusRecorderAutomosModelPath() {
        return this.opusRecorderAutomosModelPath;
    }

    public boolean getOpusRecorderMlNsEnabled() {
        return this.opusRecorderMlNsEnabled;
    }

    public int getOpusRecorderMlNsIntensity() {
        return this.opusRecorderMlNsIntensity;
    }

    public String getOpusRecorderMlNsModelPath() {
        return this.opusRecorderMlNsModelPath;
    }

    public int getSource() {
        return this.source;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceMessageRecorderConfig{encoderConfig=");
        sbA0k.append(this.encoderConfig);
        sbA0k.append(",source=");
        sbA0k.append(this.source);
        sbA0k.append(",agcEffectMode=");
        sbA0k.append(this.agcEffectMode);
        sbA0k.append(",nsEffectMode=");
        sbA0k.append(this.nsEffectMode);
        sbA0k.append(",opusRecorderMlNsEnabled=");
        sbA0k.append(this.opusRecorderMlNsEnabled);
        sbA0k.append(",opusRecorderMlNsModelPath=");
        sbA0k.append(this.opusRecorderMlNsModelPath);
        sbA0k.append(",opusRecorderMlNsIntensity=");
        sbA0k.append(this.opusRecorderMlNsIntensity);
        sbA0k.append(",opusRecorderAutomosEnabled=");
        sbA0k.append(this.opusRecorderAutomosEnabled);
        sbA0k.append(",opusRecorderAutomosModelPath=");
        return AbstractC165647oU.A0b(this.opusRecorderAutomosModelPath, sbA0k);
    }
}
