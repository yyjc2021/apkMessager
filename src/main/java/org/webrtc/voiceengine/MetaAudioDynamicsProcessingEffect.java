package org.webrtc.voiceengine;

import android.media.audiofx.DynamicsProcessing;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class MetaAudioDynamicsProcessingEffect {
    public static final String TAG = "MetaAudioDynamicsProcessingEffect";
    public int audioSessionId;

    /* renamed from: dp */
    public DynamicsProcessing f3868dp;

    public MetaAudioDynamicsProcessingEffect(int i, DynamicsProcessing.Config config) {
        String str;
        this.audioSessionId = i;
        if (WebRtcAudioEffects.canUseDynamicsProcessing()) {
            try {
                this.f3868dp = new DynamicsProcessing(0, this.audioSessionId, config);
                Logging.m493d(TAG, "Succeeded in creating DynamicsProcessing effect");
                DynamicsProcessing.Eq preEq = config.getChannelByChannelIndex(0).getPreEq();
                Logging.m493d(TAG, AbstractC10760Rg.A1D("PreEQ enabled: ", preEq.isEnabled()));
                for (int i2 = 0; i2 < preEq.getBandCount(); i2++) {
                    DynamicsProcessing.EqBand band = preEq.getBand(i2);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("PreEQ band ");
                    sbA0k.append(i2);
                    sbA0k.append(" cutoff freq: ");
                    sbA0k.append(band.getCutoffFrequency());
                    sbA0k.append("Hz, gain: ");
                    sbA0k.append(band.getGain());
                    AbstractC165627oS.A1T("dB", TAG, sbA0k);
                }
                DynamicsProcessing.Mbc mbcA0F = AbstractC165647oU.A0F(config);
                Logging.m493d(TAG, AbstractC10760Rg.A1D("MBC enabled: ", mbcA0F.isEnabled()));
                for (int i3 = 0; i3 < mbcA0F.getBandCount(); i3++) {
                    DynamicsProcessing.MbcBand band2 = mbcA0F.getBand(i3);
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("MBC band ");
                    sbA0k2.append(i3);
                    sbA0k2.append(" cutoff freq: ");
                    sbA0k2.append(band2.getCutoffFrequency());
                    sbA0k2.append("Hz, attack time: ");
                    sbA0k2.append(band2.getAttackTime());
                    sbA0k2.append("ms, release time: ");
                    sbA0k2.append(band2.getReleaseTime());
                    sbA0k2.append("ms, threshold: ");
                    sbA0k2.append(band2.getThreshold());
                    sbA0k2.append("dBFS, ratio: ");
                    sbA0k2.append(band2.getRatio());
                    sbA0k2.append(":1, kneewidth: ");
                    sbA0k2.append(band2.getKneeWidth());
                    sbA0k2.append("dB, noise gate threshold:");
                    sbA0k2.append(band2.getNoiseGateThreshold());
                    sbA0k2.append("dBFS, expander ratio: ");
                    sbA0k2.append(band2.getExpanderRatio());
                    sbA0k2.append(":1, pre gain: ");
                    sbA0k2.append(band2.getPreGain());
                    sbA0k2.append("dB, post gain: ");
                    sbA0k2.append(band2.getPostGain());
                    AbstractC165627oS.A1T("dB", TAG, sbA0k2);
                }
                DynamicsProcessing.Eq postEq = config.getChannelByChannelIndex(0).getPostEq();
                Logging.m493d(TAG, AbstractC10760Rg.A1D("PostEQ enabled: ", postEq.isEnabled()));
                for (int i4 = 0; i4 < postEq.getBandCount(); i4++) {
                    DynamicsProcessing.EqBand band3 = postEq.getBand(i4);
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("PostEQ band ");
                    sbA0k3.append(i4);
                    sbA0k3.append(" cutoff freq: ");
                    sbA0k3.append(band3.getCutoffFrequency());
                    sbA0k3.append("Hz, gain: ");
                    sbA0k3.append(band3.getGain());
                    AbstractC165627oS.A1T("dB", TAG, sbA0k3);
                }
                DynamicsProcessing.Limiter limiter = config.getChannelByChannelIndex(0).getLimiter();
                Logging.m493d(TAG, AbstractC10760Rg.A1D("Limiter enabled: ", limiter.isEnabled()));
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("Limiter attack time: ");
                sbA0k4.append(limiter.getAttackTime());
                sbA0k4.append("ms, release time: ");
                sbA0k4.append(limiter.getReleaseTime());
                sbA0k4.append("ms, threshold: ");
                sbA0k4.append(limiter.getThreshold());
                sbA0k4.append("dBFS, post gain: ");
                sbA0k4.append(limiter.getPostGain());
                sbA0k4.append("dB, ratio: ");
                sbA0k4.append(limiter.getRatio());
                sbA0k4.append(":1, link group: ");
                sbA0k4.append(limiter.getLinkGroup());
                AbstractC165627oS.A1T("", TAG, sbA0k4);
            } catch (Exception e) {
                e = e;
                str = "MetaAudioDynamicsProcessingEffect failed to create";
                Logging.m495e(TAG, str, e);
            } catch (NoClassDefFoundError e2) {
                e = e2;
                str = "MetaAudioDynamicsProcessingEffect creation encountered NoClassDefFoundError";
                Logging.m495e(TAG, str, e);
            }
        }
    }

    public synchronized void enable(boolean z) {
        DynamicsProcessing dynamicsProcessing = this.f3868dp;
        if (dynamicsProcessing != null) {
            boolean enabled = dynamicsProcessing.getEnabled();
            if (this.f3868dp.setEnabled(z) != 0) {
                Logging.m494e(TAG, "Failed to set the DynamicsProcessing state");
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("DynamicsProcessing: was ");
            AbstractC165637oT.A1S(enabled ? "enabled" : "disabled", sbA0k, z);
            AbstractC165627oS.A1T(this.f3868dp.getEnabled() ? "enabled" : "disabled", TAG, sbA0k);
        }
    }

    public synchronized void release() {
        DynamicsProcessing dynamicsProcessing = this.f3868dp;
        if (dynamicsProcessing != null) {
            dynamicsProcessing.release();
            this.f3868dp = null;
        }
    }
}
