package com.facebook.cameracore.mediapipeline.services.audio.implementation;

import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.musiceffect.AudioServiceConfigurationAnnouncer;
import com.facebook.cameracore.util.Reference;
import com.facebook.jni.HybridData;
import p000X.AbstractC93734aB;
import p000X.C207839te;
import p000X.C21139A9v;
import p000X.C21140A9w;
import p000X.InterfaceC21933Acs;

/* loaded from: classes5.dex */
public class AudioServiceConfigurationHybrid extends ServiceConfiguration {
    public final C207839te mConfiguration;
    public final InterfaceC21933Acs mPlatformReleaser = new C21140A9w(this);

    public AudioServiceConfigurationHybrid(C207839te c207839te) {
        this.mHybridData = initHybrid(c207839te.A04);
        this.mConfiguration = c207839te;
    }

    private native HybridData initHybrid(boolean z);

    public Reference createAudioPlatform() {
        AudioPlatformComponentHostImpl audioPlatformComponentHostImpl = new AudioPlatformComponentHostImpl(this.mConfiguration.A03, null);
        C207839te c207839te = this.mConfiguration;
        audioPlatformComponentHostImpl.setMuted(false);
        audioPlatformComponentHostImpl.mAudioLogger = c207839te.A01;
        c207839te.A02 = AbstractC93734aB.A1C(audioPlatformComponentHostImpl);
        return new C21139A9v(this.mPlatformReleaser, audioPlatformComponentHostImpl);
    }

    public AudioGraphClientProvider getAudioGraphClientProvider() {
        return this.mConfiguration.A00;
    }

    public AudioServiceConfigurationAnnouncer getAudioServiceConfigurationAnnouncer() {
        return null;
    }
}
