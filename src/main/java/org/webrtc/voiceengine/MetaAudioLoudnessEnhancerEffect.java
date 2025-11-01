package org.webrtc.voiceengine;

import android.media.audiofx.LoudnessEnhancer;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C8UW;

/* loaded from: classes5.dex */
public class MetaAudioLoudnessEnhancerEffect {
    public static final String TAG = "MetaAudioLoudnessEnhancerEffect";

    /* renamed from: le */
    public LoudnessEnhancer f3869le;

    public MetaAudioLoudnessEnhancerEffect(int i, C8UW c8uw) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        String str;
        if (WebRtcAudioEffects.canUseLoudnessEnhancer()) {
            try {
                this.f3869le = new LoudnessEnhancer(i);
            } catch (Exception e) {
                Logging.m495e(TAG, "MetaAudioLoudnessEnhancerEffect failed to create LoudnessEnhancer object", e);
                this.f3869le = null;
            } catch (NoClassDefFoundError e2) {
                Logging.m495e(TAG, "MetaAudioLoudnessEnhancerEffect creation encountered NoClassDefFoundError", e2);
            }
            LoudnessEnhancer loudnessEnhancer = this.f3869le;
            if (loudnessEnhancer != null) {
                Logging.m493d(TAG, AbstractC10760Rg.A0U("LoudnessEnhancer: Prior target gain(dB): ", loudnessEnhancer.getTargetGain() / 100.0f));
                if (c8uw != null) {
                    this.f3869le.setTargetGain(c8uw.A00 * 100);
                    Logging.m493d(TAG, AbstractC10760Rg.A0U("LoudnessEnhancer: Current target gain(dB): ", this.f3869le.getTargetGain() / 100.0f));
                    return;
                }
                str = "LoudnessEnhancer config is null!";
            } else {
                str = "Failed to create LoudnessEnhancer effect!";
            }
            Logging.m494e(TAG, str);
        }
    }

    public synchronized void enable(boolean z) {
        LoudnessEnhancer loudnessEnhancer = this.f3869le;
        if (loudnessEnhancer != null) {
            boolean enabled = loudnessEnhancer.getEnabled();
            if (this.f3869le.setEnabled(z) != 0) {
                Logging.m494e(TAG, "Failed to set the LoudnessEnhancer state");
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("LoudnessEnhancer: was ");
            AbstractC165637oT.A1S(enabled ? "enabled" : "disabled", sbA0k, z);
            AbstractC165627oS.A1T(this.f3869le.getEnabled() ? "enabled" : "disabled", TAG, sbA0k);
        }
    }

    public synchronized void release() {
        LoudnessEnhancer loudnessEnhancer = this.f3869le;
        if (loudnessEnhancer != null) {
            loudnessEnhancer.release();
            this.f3869le = null;
        }
    }
}
