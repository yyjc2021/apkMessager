package com.facebook.traffic.tasosvideobwe;

import android.os.Handler;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2RequestContext;
import com.facebook.traffic.nts.tasos.bwemanager.VideoEstimateSnapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C115365bj;
import p000X.C116035cz;
import p000X.C116045d2;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC161807hi;
import p000X.InterfaceC164157lg;
import p000X.InterfaceC165187nV;
import p000X.InterfaceC165427nw;
import p000X.InterfaceC55897Rrz;
import p000X.InterfaceC56114RwE;

/* loaded from: classes10.dex */
public final class TasosVideoBandwidthMeter implements InterfaceC56114RwE {
    public final AbrContextAwareConfiguration abrContextAwareConfiguration;
    public Long cachedUnscaledBwe;
    public final C116035cz clientBandwidthMeter;
    public final C115365bj heroPlayerBandwidthSetting;

    public TasosVideoBandwidthMeter(InterfaceC165427nw interfaceC165427nw, AbrContextAwareConfiguration abrContextAwareConfiguration, C115365bj c115365bj) {
        C18P.A1I(interfaceC165427nw, abrContextAwareConfiguration);
        this.heroPlayerBandwidthSetting = c115365bj;
        this.abrContextAwareConfiguration = abrContextAwareConfiguration;
        this.clientBandwidthMeter = new C116035cz(interfaceC165427nw, abrContextAwareConfiguration);
    }

    @Override // p000X.C5Jz
    public void addEventListener(Handler handler, InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0I(handler, interfaceC161807hi);
    }

    @Override // p000X.InterfaceC56114RwE
    public int getAvailableSamples() {
        return this.clientBandwidthMeter.getAvailableSamples();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @Override // p000X.InterfaceC56114RwE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC164157lg getBandwidthEstimate() {
        BWEManagerV2 bWEManager;
        InterfaceC164157lg tasosVideoBandwidthEstimate;
        Long unscaledTasosBweEstimate;
        TasosInterface tasosInterface = TasosInterface.Companion._instance;
        VideoBandwidthEstimate bandwidthEstimate = this.clientBandwidthMeter.getBandwidthEstimate();
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null) {
            if (tasosInterface == null || (bWEManager = tasosInterface.getBWEManager()) == null) {
                return bandwidthEstimate;
            }
            BWEManagerV2RequestContext bWEManagerV2RequestContext = new BWEManagerV2RequestContext(1, this.abrContextAwareConfiguration.isPrefetch);
            C115365bj c115365bj2 = this.heroPlayerBandwidthSetting;
            if (c115365bj2 == null || !c115365bj2.useUnscaledBweApiFromTasos) {
                VideoEstimateSnapshot videoEstimateSnapshot = bWEManager.getVideoEstimateSnapshot(bWEManagerV2RequestContext, new ClientVideoEstimateSnapshotImpl(bandwidthEstimate));
                C115365bj c115365bj3 = this.heroPlayerBandwidthSetting;
                tasosVideoBandwidthEstimate = (c115365bj3 == null || !c115365bj3.useSimplifiedTasosBandwidthEstimate) ? new TasosVideoBandwidthEstimate(videoEstimateSnapshot, bandwidthEstimate, c115365bj3) : new TasosVideoBandwidthEstimateSimplified(videoEstimateSnapshot, bandwidthEstimate, c115365bj3, null, this.abrContextAwareConfiguration.isOnWifi(), this.abrContextAwareConfiguration.isPrefetch);
            } else {
                boolean z = c115365bj2.cacheUnscaledBweApiFromTasos;
                if (!z || (unscaledTasosBweEstimate = this.cachedUnscaledBwe) == null) {
                    unscaledTasosBweEstimate = bWEManager.getUnscaledTasosBweEstimate(bWEManagerV2RequestContext);
                    if (z) {
                        this.cachedUnscaledBwe = unscaledTasosBweEstimate;
                    }
                }
                tasosVideoBandwidthEstimate = new TasosVideoBandwidthEstimateSimplified(null, bandwidthEstimate, this.heroPlayerBandwidthSetting, unscaledTasosBweEstimate, this.abrContextAwareConfiguration.isOnWifi(), this.abrContextAwareConfiguration.isPrefetch);
            }
        } else if (c115365bj.enableReturnWrappedVideoBandwidthEstimate) {
            tasosVideoBandwidthEstimate = new DelegatingVideoBandwidthEstimate(bandwidthEstimate);
        } else if (c115365bj.enableReturnAlternateVideoBandwidthEstimate) {
            tasosVideoBandwidthEstimate = new AlternateVideoBandwidthEstimate(bandwidthEstimate);
        }
        return tasosVideoBandwidthEstimate;
    }

    @Override // p000X.C5Jz
    public long getBitrateEstimate() {
        return this.clientBandwidthMeter.getBitrateEstimate();
    }

    @Override // p000X.InterfaceC56114RwE
    public C116045d2 getInbandBandwidthEstimate(String str, String str2) {
        C24750yX.A0G(str2, 1);
        return this.clientBandwidthMeter.getInbandBandwidthEstimate(str, str2);
    }

    public final long getLastResponseSizeInBytes() {
        return this.clientBandwidthMeter.A00();
    }

    public final long getLastResponseTTLBInMs() {
        return this.clientBandwidthMeter.A01();
    }

    public /* synthetic */ long getTimeToFirstByteEstimateUs() {
        return -9223372036854775807L;
    }

    @Override // p000X.C5Jz
    public InterfaceC165187nV getTransferListener() {
        return this.clientBandwidthMeter.A02;
    }

    @Override // p000X.C5Jz
    public void removeEventListener(InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0G(interfaceC161807hi, 0);
    }

    public final void setEventListener(InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0G(interfaceC161807hi, 0);
        this.clientBandwidthMeter.A01 = interfaceC161807hi;
    }

    public /* synthetic */ TasosVideoBandwidthMeter(InterfaceC165427nw interfaceC165427nw, AbrContextAwareConfiguration abrContextAwareConfiguration, C115365bj c115365bj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC165427nw, abrContextAwareConfiguration, (i & 4) != 0 ? null : c115365bj);
    }

    @Override // p000X.C5Jz
    public /* bridge */ /* synthetic */ InterfaceC55897Rrz getTransferListener() {
        return this.clientBandwidthMeter.A02;
    }
}
