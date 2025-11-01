package com.facebook.spectrum.plugins;

import com.facebook.jni.HybridData;
import p000X.QUZ;

/* loaded from: classes10.dex */
public class SpectrumPluginWebp extends SpectrumPlugin {
    public static SpectrumPluginWebp sInstance;
    public HybridData mHybridData;

    private native HybridData initHybrid();

    private native long nativeCreatePlugin();

    @Override // com.facebook.spectrum.plugins.SpectrumPlugin
    public long createPlugin() {
        return nativeCreatePlugin();
    }

    @Override // com.facebook.spectrum.plugins.SpectrumPlugin
    public synchronized void ensureLoadedAndInitialized() {
        HybridData hybridData = this.mHybridData;
        if (hybridData == null || !hybridData.isValid()) {
            QUZ.A00("spectrumpluginwebp");
            this.mHybridData = initHybrid();
        }
    }
}
