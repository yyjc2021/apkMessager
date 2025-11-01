package com.facebook.profilo.provider.network;

import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.tigon.fbtigon.FBTigonService;
import java.util.concurrent.Executor;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes4.dex */
public final class NetworkTigonLigerProvider extends AbstractC24870yj {
    public FBTigonService A00;
    public Executor A01;
    public NetworkTigonLigerHybrid A02;

    private NetworkTigonLigerHybrid A00() {
        NetworkTigonLigerHybrid networkTigonLigerHybrid = this.A02;
        if (networkTigonLigerHybrid != null) {
            return networkTigonLigerHybrid;
        }
        FBTigonService fBTigonService = this.A00;
        if (fBTigonService == null) {
            throw AnonymousClass001.A0P("Neither TigonVideoService nor FBTigonService set");
        }
        Executor executor = this.A01;
        MultiBufferLogger logger = getLogger();
        NetworkTigonLigerHybrid networkTigonLigerHybrid2 = new NetworkTigonLigerHybrid();
        networkTigonLigerHybrid2.mHybridData = NetworkTigonLigerHybrid.initHybrid(logger);
        networkTigonLigerHybrid2.setTigonService(fBTigonService, executor);
        this.A02 = networkTigonLigerHybrid2;
        return networkTigonLigerHybrid2;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(2125425550);
        A00().nativeDisable();
        C0DX.A09(-1480913666, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        int iA03 = C0DX.A03(-313598717);
        A00().nativeEnable(TraceEvents.isEnabled(ExternalProviders.A03.A01), TraceEvents.isEnabled(ExternalProviders.A04.A01), TraceEvents.isEnabled(ExternalProviders.A05.A01));
        C0DX.A09(-1492366710, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return ExternalProviders.A04.A01 | ExternalProviders.A03.A01 | ExternalProviders.A05.A01;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        NetworkTigonLigerHybrid networkTigonLigerHybrid = this.A02;
        if (networkTigonLigerHybrid == null) {
            return 0;
        }
        int i = networkTigonLigerHybrid.nativeIsTigonObserverEnabled() ? 0 | ExternalProviders.A03.A01 : 0;
        if (this.A02.nativeIsIngressLigerCodecLoggerEnabled()) {
            i |= ExternalProviders.A04.A01;
        }
        return this.A02.nativeIsEgressLigerCodecLoggerEnabled() ? i | ExternalProviders.A05.A01 : i;
    }
}
