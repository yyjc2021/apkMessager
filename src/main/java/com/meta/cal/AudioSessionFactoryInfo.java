package com.meta.cal;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes5.dex */
public final class AudioSessionFactoryInfo {
    public final String captionDecoderConfig;
    public final String modelName;
    public final short modelVersion;

    public AudioSessionFactoryInfo(String str, String str2, short s) {
        this.captionDecoderConfig = str;
        this.modelName = str2;
        this.modelVersion = s;
    }

    public String getCaptionDecoderConfig() {
        return this.captionDecoderConfig;
    }

    public String getModelName() {
        return this.modelName;
    }

    public short getModelVersion() {
        return this.modelVersion;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioSessionFactoryInfo{captionDecoderConfig=");
        sbA0k.append(this.captionDecoderConfig);
        sbA0k.append(",modelName=");
        sbA0k.append(this.modelName);
        sbA0k.append(",modelVersion=");
        sbA0k.append((int) this.modelVersion);
        return C18O.A0n(sbA0k);
    }
}
