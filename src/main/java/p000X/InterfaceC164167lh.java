package p000X;

import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;

/* renamed from: X.7lh */
/* loaded from: classes4.dex */
public interface InterfaceC164167lh {
    void addSample(long j, long j2, long j3, long j4, long j5, boolean z, boolean z2);

    VideoBandwidthEstimate getBandwidthEstimate(AbrContextAwareConfiguration abrContextAwareConfiguration);

    void reset(C115315be c115315be);
}
