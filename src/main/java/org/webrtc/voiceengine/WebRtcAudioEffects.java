package org.webrtc.voiceengine;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.DynamicsProcessing;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C8UW;

/* loaded from: classes5.dex */
public class WebRtcAudioEffects {
    public static final UUID AOSP_ACOUSTIC_ECHO_CANCELER = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
    public static final UUID AOSP_NOISE_SUPPRESSOR = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    public static final boolean DEBUG = false;
    public static final String TAG = "WebRtcAudioEffects";
    public static AudioEffect.Descriptor[] cachedEffects;

    /* renamed from: dp */
    public static volatile MetaAudioDynamicsProcessingEffect f3870dp;

    /* renamed from: le */
    public static volatile MetaAudioLoudnessEnhancerEffect f3871le;
    public AcousticEchoCanceler aec;
    public C8UW leConfig = new C8UW();

    /* renamed from: ns */
    public NoiseSuppressor f3872ns;
    public boolean shouldEnableAec;
    public boolean shouldEnableDp;
    public boolean shouldEnableLe;
    public boolean shouldEnableNs;

    public WebRtcAudioEffects() {
        Logging.m493d(TAG, AbstractC10760Rg.A0Z("ctor", WebRtcAudioUtils.getThreadInfo()));
    }

    public static void assertTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean canUseAcousticEchoCanceler() {
        boolean z;
        if (!isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC) || WebRtcAudioUtils.useWebRtcBasedAcousticEchoCanceler() || isAcousticEchoCancelerBlacklisted()) {
            z = false;
        } else {
            z = true;
            if (isAcousticEchoCancelerExcludedByUUID()) {
            }
        }
        Logging.m493d(TAG, AbstractC10760Rg.A1D("canUseAcousticEchoCanceler: ", z));
        return z;
    }

    public static boolean canUseDynamicsProcessing() {
        boolean zIsEffectTypeAvailable = isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_DYNAMICS_PROCESSING);
        Logging.m493d(TAG, AbstractC10760Rg.A1D("canUseDynamicsProcessing: ", zIsEffectTypeAvailable));
        return zIsEffectTypeAvailable;
    }

    public static boolean canUseLoudnessEnhancer() {
        boolean zIsEffectTypeAvailable = isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_LOUDNESS_ENHANCER);
        Logging.m493d(TAG, AbstractC10760Rg.A1D("canUseLoudnessEnhancer: ", zIsEffectTypeAvailable));
        return zIsEffectTypeAvailable;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean canUseNoiseSuppressor() {
        boolean z;
        if (!isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS) || WebRtcAudioUtils.useWebRtcBasedNoiseSuppressor() || isNoiseSuppressorBlacklisted()) {
            z = false;
        } else {
            z = true;
            if (isNoiseSuppressorExcludedByUUID()) {
            }
        }
        Logging.m493d(TAG, AbstractC10760Rg.A1D("canUseNoiseSuppressor: ", z));
        return z;
    }

    public static WebRtcAudioEffects create() {
        return new WebRtcAudioEffects();
    }

    private boolean effectTypeIsVoIP(UUID uuid) {
        UUID uuid2 = AudioEffect.EFFECT_TYPE_AEC;
        if (!uuid2.equals(uuid) || !isEffectTypeAvailable(uuid2)) {
            UUID uuid3 = AudioEffect.EFFECT_TYPE_NS;
            if (!uuid3.equals(uuid) || !isEffectTypeAvailable(uuid3)) {
                return false;
            }
        }
        return true;
    }

    public static AudioEffect.Descriptor[] getAvailableEffects() {
        AudioEffect.Descriptor[] descriptorArr = cachedEffects;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        Logging.m493d(TAG, "Querying available audio effects begin");
        cachedEffects = AudioEffect.queryEffects();
        Logging.m493d(TAG, "Querying available audio effects end");
        return cachedEffects;
    }

    public static boolean isAcousticEchoCancelerBlacklisted() {
        List listAsList = Arrays.asList(WebRtcAudioUtils.BLACKLISTED_AEC_MODELS);
        String str = Build.MODEL;
        boolean zContains = listAsList.contains(str);
        if (zContains) {
            Logging.m497w(TAG, AbstractC10760Rg.A0Z(str, " is blacklisted for HW AEC usage!"));
        }
        return zContains;
    }

    public static boolean isAcousticEchoCancelerEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC);
    }

    public static boolean isAcousticEchoCancelerExcludedByUUID() {
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_AEC) && descriptor.uuid.equals(AOSP_ACOUSTIC_ECHO_CANCELER)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC);
    }

    public static boolean isDynamicsProcessingEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_DYNAMICS_PROCESSING);
    }

    public static boolean isDynamicsProcessingSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_DYNAMICS_PROCESSING);
    }

    public static boolean isEffectTypeAvailable(UUID uuid) {
        AudioEffect.Descriptor[] availableEffects = getAvailableEffects();
        if (availableEffects == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : availableEffects) {
            if (descriptor.type.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isLoudnessEnhancerEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_LOUDNESS_ENHANCER);
    }

    public static boolean isLoudnessEnhancerSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_LOUDNESS_ENHANCER);
    }

    public static boolean isNoiseSuppressorBlacklisted() {
        List listAsList = Arrays.asList(WebRtcAudioUtils.BLACKLISTED_NS_MODELS);
        String str = Build.MODEL;
        boolean zContains = listAsList.contains(str);
        if (zContains) {
            Logging.m497w(TAG, AbstractC10760Rg.A0Z(str, " is blacklisted for HW NS usage!"));
        }
        return zContains;
    }

    public static boolean isNoiseSuppressorEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS);
    }

    public static boolean isNoiseSuppressorExcludedByUUID() {
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_NS) && descriptor.uuid.equals(AOSP_NOISE_SUPPRESSOR)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorSupported() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS);
    }

    public static void toggleAudioPlayerEffects(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A1D("toggleAudioPlayerEffects to ", z));
        try {
            if (f3870dp != null) {
                f3870dp.enable(z);
            }
            if (f3871le != null) {
                f3871le.enable(z);
            }
        } catch (Exception e) {
            Logging.m495e(TAG, "Failed to toggle audio effects for the player", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0051 A[Catch: all -> 0x0169, TryCatch #1 {, blocks: (B:95:0x0001, B:97:0x0011, B:99:0x0017, B:101:0x0020, B:103:0x002b, B:105:0x002f, B:108:0x0037, B:110:0x0051, B:112:0x005e, B:114:0x006a, B:113:0x0063, B:116:0x0072, B:118:0x0076, B:120:0x007c, B:123:0x0099, B:125:0x009d, B:127:0x00a8, B:129:0x00b0, B:130:0x00b7, B:132:0x00bf, B:134:0x00c7, B:136:0x00cf, B:139:0x00d7, B:141:0x00df, B:142:0x00e4, B:148:0x00fb, B:151:0x0108, B:146:0x00f3, B:152:0x010b, B:154:0x0113, B:157:0x011f, B:159:0x0127, B:161:0x012d, B:163:0x0135, B:164:0x013a, B:170:0x014e, B:173:0x015b, B:175:0x0162), top: B:183:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void enable(int i, boolean z) {
        boolean z2;
        boolean z3;
        Logging.m493d(TAG, AbstractC10760Rg.A0i("enable(audioSession=", ")", i));
        if (z) {
            if (isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC)) {
                AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(i);
                this.aec = acousticEchoCancelerCreate;
                if (acousticEchoCancelerCreate != null) {
                    boolean enabled = acousticEchoCancelerCreate.getEnabled();
                    if (this.shouldEnableAec) {
                        boolean z4 = canUseAcousticEchoCanceler();
                        if (this.aec.setEnabled(z4) != 0) {
                            Logging.m494e(TAG, "Failed to set the AcousticEchoCanceler state");
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("AcousticEchoCanceler: was ");
                        AbstractC165637oT.A1S(enabled ? "enabled" : "disabled", sbA0k, z4);
                        AbstractC165627oS.A1T(this.aec.getEnabled() ? "enabled" : "disabled", TAG, sbA0k);
                    }
                } else {
                    Logging.m494e(TAG, "Failed to create the AcousticEchoCanceler instance");
                }
            }
            if (isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS)) {
                NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(i);
                this.f3872ns = noiseSuppressorCreate;
                if (noiseSuppressorCreate != null) {
                    boolean enabled2 = noiseSuppressorCreate.getEnabled();
                    z2 = this.shouldEnableNs && canUseNoiseSuppressor();
                    if (this.f3872ns.setEnabled(z2) != 0) {
                        Logging.m494e(TAG, "Failed to set the NoiseSuppressor state");
                    }
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("NoiseSuppressor: was ");
                    AbstractC165637oT.A1S(enabled2 ? "enabled" : "disabled", sbA0k2, z2);
                    AbstractC165627oS.A1T(this.f3872ns.getEnabled() ? "enabled" : "disabled", TAG, sbA0k2);
                } else {
                    Logging.m494e(TAG, "Failed to create the NoiseSuppressor instance");
                }
            }
        } else {
            assertTrue(AnonymousClass001.A1T(this.aec));
            assertTrue(AnonymousClass001.A1T(this.f3872ns));
            if (isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_LOUDNESS_ENHANCER)) {
                if (this.shouldEnableLe) {
                    z3 = true;
                    if (!canUseLoudnessEnhancer()) {
                    }
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("LoudnessEnhancer enabled state is ");
                    sbA0k3.append(z3);
                    sbA0k3.append(" for audio session: ");
                    Logging.m493d(TAG, AbstractC93734aB.A1A(sbA0k3, i));
                    if (z3) {
                        f3871le = new MetaAudioLoudnessEnhancerEffect(i, this.leConfig);
                        if (f3871le != null) {
                            f3871le.enable(z3);
                        } else {
                            Logging.m494e(TAG, "Failed to create the Meta LoudnessEnhancer instance");
                        }
                    }
                }
                z3 = false;
                StringBuilder sbA0k32 = AnonymousClass001.A0k();
                sbA0k32.append("LoudnessEnhancer enabled state is ");
                sbA0k32.append(z3);
                sbA0k32.append(" for audio session: ");
                Logging.m493d(TAG, AbstractC93734aB.A1A(sbA0k32, i));
                if (z3) {
                }
            }
            if (isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_DYNAMICS_PROCESSING)) {
                z2 = this.shouldEnableDp && canUseDynamicsProcessing();
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("DynamicsProcessing enabled state is ");
                sbA0k4.append(z2);
                sbA0k4.append(" for audio session: ");
                Logging.m493d(TAG, AbstractC93734aB.A1A(sbA0k4, i));
                if (z2) {
                    try {
                        DynamicsProcessing.Config config = MetaAudioDynamicsProcessingEffectConfig.config;
                        if (config != null) {
                            f3870dp = new MetaAudioDynamicsProcessingEffect(i, config);
                            if (f3870dp != null) {
                                f3870dp.enable(z2);
                            }
                        }
                    } catch (Exception e) {
                        Logging.m495e(TAG, "Failed to create the Meta DynamicsProcessing instance", e);
                    }
                }
            }
        }
    }

    public synchronized void release() {
        Logging.m493d(TAG, "release");
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
        }
        NoiseSuppressor noiseSuppressor = this.f3872ns;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
            this.f3872ns = null;
        }
        if (f3871le != null) {
            f3871le.release();
            f3871le = null;
        }
        if (f3870dp != null) {
            f3870dp.release();
            f3870dp = null;
        }
    }

    public boolean setAEC(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setAEC(", ")", z));
        if (!canUseAcousticEchoCanceler()) {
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

    public boolean setBuiltInEQPreset(int i) {
        Logging.m497w(TAG, "Platform EQ is not supported");
        return false;
    }

    public boolean setBuiltInLEGainDb(int i) {
        if (canUseLoudnessEnhancer()) {
            this.leConfig.A00 = i;
            return true;
        }
        Logging.m497w(TAG, "Platform LE is not supported");
        this.shouldEnableLe = false;
        return false;
    }

    public boolean setDP(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setDP(", ")", z));
        if (!canUseDynamicsProcessing()) {
            Logging.m497w(TAG, "Platform DP is not supported");
            this.shouldEnableDp = false;
            return false;
        }
        if (f3870dp == null || z == this.shouldEnableDp) {
            this.shouldEnableDp = z;
            return true;
        }
        Logging.m494e(TAG, "Platform DP state can't be modified while playing");
        return false;
    }

    public boolean setLE(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setLE(", ")", z));
        if (!canUseLoudnessEnhancer()) {
            Logging.m497w(TAG, "Platform LE is not supported");
            this.shouldEnableLe = false;
            return false;
        }
        if (f3871le == null || z == this.shouldEnableLe) {
            this.shouldEnableLe = z;
            return true;
        }
        Logging.m494e(TAG, "Platform LE state can't be modified while playing");
        return false;
    }

    public boolean setNS(boolean z) {
        Logging.m493d(TAG, AbstractC10760Rg.A19("setNS(", ")", z));
        if (!canUseNoiseSuppressor()) {
            Logging.m497w(TAG, "Platform NS is not supported");
            this.shouldEnableNs = false;
            return false;
        }
        if (this.f3872ns == null || z == this.shouldEnableNs) {
            this.shouldEnableNs = z;
            return true;
        }
        Logging.m494e(TAG, "Platform NS state can't be modified while recording");
        return false;
    }
}
