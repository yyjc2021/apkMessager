package org.webrtc.audio;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.NoiseSuppressor;
import java.util.UUID;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class WebRtcAudioEffects {
    public static final UUID AOSP_ACOUSTIC_ECHO_CANCELER = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
    public static final UUID AOSP_NOISE_SUPPRESSOR = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    public static final boolean DEBUG = false;
    public static final String TAG = "WebRtcAudioEffectsExternal";
    public static AudioEffect.Descriptor[] cachedEffects;
    public AcousticEchoCanceler aec;

    /* renamed from: ns */
    public NoiseSuppressor f3866ns;
    public boolean shouldEnableAec;
    public boolean shouldEnableNs;

    public WebRtcAudioEffects() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private boolean effectTypeIsVoIP(UUID uuid) {
        if (AudioEffect.EFFECT_TYPE_AEC.equals(uuid) && isAcousticEchoCancelerSupported()) {
            return true;
        }
        return AudioEffect.EFFECT_TYPE_NS.equals(uuid) && isNoiseSuppressorSupported();
    }

    public static AudioEffect.Descriptor[] getAvailableEffects() {
        AudioEffect.Descriptor[] descriptorArr = cachedEffects;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
        cachedEffects = descriptorArrQueryEffects;
        return descriptorArrQueryEffects;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC, AOSP_ACOUSTIC_ECHO_CANCELER);
    }

    public static boolean isEffectTypeAvailable(UUID uuid, UUID uuid2) {
        AudioEffect.Descriptor[] availableEffects = getAvailableEffects();
        if (availableEffects == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : availableEffects) {
            if (descriptor.type.equals(uuid)) {
                return !r1.uuid.equals(uuid2);
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS, AOSP_NOISE_SUPPRESSOR);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable(int i) throws IllegalStateException {
        Logging.m493d(TAG, AbstractC10760Rg.A0i("enable(audioSession=", ")", i));
        assertTrue(AnonymousClass001.A1T(this.aec));
        assertTrue(AnonymousClass001.A1T(this.f3866ns));
        if (isAcousticEchoCancelerSupported()) {
            AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(i);
            this.aec = acousticEchoCancelerCreate;
            if (acousticEchoCancelerCreate != null) {
                boolean enabled = acousticEchoCancelerCreate.getEnabled();
                if (this.shouldEnableAec) {
                    boolean z = isAcousticEchoCancelerSupported();
                    if (this.aec.setEnabled(z) != 0) {
                        Logging.m494e(TAG, "Failed to set the AcousticEchoCanceler state");
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("AcousticEchoCanceler: was ");
                    sbA0k.append(enabled ? "enabled" : "disabled");
                    sbA0k.append(", enable: ");
                    sbA0k.append(z);
                    sbA0k.append(", is now: ");
                    AbstractC165627oS.A1T(this.aec.getEnabled() ? "enabled" : "disabled", TAG, sbA0k);
                }
            } else {
                Logging.m494e(TAG, "Failed to create the AcousticEchoCanceler instance");
            }
        }
        if (isNoiseSuppressorSupported()) {
            NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(i);
            this.f3866ns = noiseSuppressorCreate;
            if (noiseSuppressorCreate == null) {
                Logging.m494e(TAG, "Failed to create the NoiseSuppressor instance");
                return;
            }
            boolean enabled2 = noiseSuppressorCreate.getEnabled();
            boolean z2 = this.shouldEnableNs && isNoiseSuppressorSupported();
            if (this.f3866ns.setEnabled(z2) != 0) {
                Logging.m494e(TAG, "Failed to set the NoiseSuppressor state");
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("NoiseSuppressor: was ");
            sbA0k2.append(enabled2 ? "enabled" : "disabled");
            sbA0k2.append(", enable: ");
            sbA0k2.append(z2);
            sbA0k2.append(", is now: ");
            AbstractC165627oS.A1T(this.f3866ns.getEnabled() ? "enabled" : "disabled", TAG, sbA0k2);
        }
    }

    public void release() {
        Logging.m493d(TAG, "release");
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
        }
        NoiseSuppressor noiseSuppressor = this.f3866ns;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
            this.f3866ns = null;
        }
    }

    public boolean setAEC(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setAEC(", ")", z));
        if (!isAcousticEchoCancelerSupported()) {
            Logging.m497w(TAG, "Platform AEC is not supported");
            this.shouldEnableAec = false;
            return false;
        }
        if (this.aec == null || z == this.shouldEnableAec) {
            this.shouldEnableAec = z;
            return true;
        }
        Logging.m494e(TAG, "Platform AEC state can't be modified while recording");
        return false;
    }

    public boolean setNS(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setNS(", ")", z));
        if (!isNoiseSuppressorSupported()) {
            Logging.m497w(TAG, "Platform NS is not supported");
            this.shouldEnableNs = false;
            return false;
        }
        if (this.f3866ns == null || z == this.shouldEnableNs) {
            this.shouldEnableNs = z;
            return true;
        }
        Logging.m494e(TAG, "Platform NS state can't be modified while recording");
        return false;
    }

    public boolean toggleNS(boolean z) {
        if (this.f3866ns == null) {
            Logging.m494e(TAG, "Attempting to enable or disable nonexistent NoiseSuppressor.");
        } else {
            Logging.m493d(TAG, AbstractC10760Rg.A19("toggleNS(", ")", z));
            if (this.f3866ns.setEnabled(z) == 0) {
                return true;
            }
        }
        return false;
    }
}
