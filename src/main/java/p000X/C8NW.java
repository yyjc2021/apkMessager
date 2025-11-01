package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.appstate.gen.AppstateFeatureFactory;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.audiomodule.gen.AudioModuleFeatureFactory;
import com.facebook.rsys.callinfo.gen.CallInfoFeatureFactory;
import com.facebook.rsys.callinfo.gen.CallInfoStore;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorFeatureFactory;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.codecavatarstatesync.gen.CodecAvatarStateSyncFeatureFactory;
import com.facebook.rsys.connectfunnel.gen.ConnectFunnelFeatureFactory;
import com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy;
import com.facebook.rsys.countdowntimer.gen.CountdownTimerProxy;
import com.facebook.rsys.dcc.gen.DccFeatureFactory;
import com.facebook.rsys.dtmf.gen.DtmfFeatureFactory;
import com.facebook.rsys.extensions.gen.CallClientContext;
import com.facebook.rsys.grid.gen.GridDisplayEligibleStates;
import com.facebook.rsys.grid.gen.GridFeatureFactory;
import com.facebook.rsys.grid.gen.GridOrderingParameters;
import com.facebook.rsys.grid.gen.GridProxy;
import com.facebook.rsys.hdvideo.gen.HdVideoApi;
import com.facebook.rsys.hdvideo.gen.HdVideoFeatureFactory;
import com.facebook.rsys.hdvideo.gen.HdVideoProxy;
import com.facebook.rsys.livevideo.gen.LiveVideoProxy;
import com.facebook.rsys.livevideo.gen.LiveVideoStore;
import com.facebook.rsys.lowbandwidthoptimizer.gen.FbAnalyticsProxy;
import com.facebook.rsys.lowbandwidthoptimizer.gen.LowBandwidthOptimizerFeatureFactory;
import com.facebook.rsys.mediaprocessing.gen.MediaProcessingFeatureFactory;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridParams;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridProxy;
import com.facebook.rsys.netobject.feature.gen.NetObjectFeatureFactory;
import com.facebook.rsys.networkinfo.gen.NetworkInfoFeatureFactory;
import com.facebook.rsys.networkinfo.gen.NetworkInfoProxy;
import com.facebook.rsys.raisehands.gen.RaiseHandsFeatureFactory;
import com.facebook.rsys.raisehands.gen.RaiseHandsProxy;
import com.facebook.rsys.reactions.gen.ReactionsFeatureFactory;
import com.facebook.rsys.reactions.gen.ReactionsProxy;
import com.facebook.rsys.realtimesession.feature.gen.RealtimeSessionFeatureFactory;
import com.facebook.rsys.screenshare.feature.gen.ScreenShareFeatureFactory;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import com.facebook.rsys.starrating.gen.StarRatingFeatureFactory;
import com.facebook.rsys.starrating.gen.StarRatingProxy;
import com.facebook.rsys.syncedclock.gen.SyncedClockProxy;
import com.facebook.rsys.trafficshaping.gen.TrafficShapingFeatureFactory;
import com.facebook.rsys.trafficshaping.gen.TrafficShapingProxy;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationFeatureFactory;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy;
import com.facebook.rsys.videoscore.gen.VideoScoreFeatureFactory;
import com.facebook.rsys.videoscore.gen.VideoScoreProxy;
import com.facebook.rsys.view.gen.ViewFeatureFactory;
import com.facebook.rsys.view.gen.ViewProxy;
import com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateFeatureFactory;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.8NW */
/* loaded from: classes5.dex */
public final class C8NW extends CallClientContext {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final ScreenShareProxy A0B;
    public final String A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final Context A0F;
    public final C40811JTm A0G;
    public final AudioModule A0H;
    public final VideoScoreProxy A0I;
    public final boolean A0J;

    public C8NW(Context context, FbUserSession fbUserSession, C40811JTm c40811JTm, AudioModule audioModule, ScreenShareProxy screenShareProxy, VideoScoreProxy videoScoreProxy, String str, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(screenShareProxy, 3);
        this.A00 = context;
        this.A0C = str;
        this.A0B = screenShareProxy;
        this.A0H = audioModule;
        this.A0I = videoScoreProxy;
        this.A01 = fbUserSession;
        this.A0J = z;
        this.A0G = c40811JTm;
        Integer num = C0RG.A0C;
        this.A0D = AnonymousClass016.A00(num, new C186548qD(this, 47));
        this.A09 = C273518x.A00(66855);
        this.A02 = C273318u.A00(67583);
        this.A05 = C273318u.A00(68212);
        this.A08 = C273318u.A00(68209);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68216);
        this.A03 = C273318u.A00(68147);
        this.A07 = C273318u.A00(68215);
        this.A06 = C273518x.A00(68207);
        this.A04 = C273318u.A00(68214);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0F = contextA00;
        this.A0E = AnonymousClass016.A00(num, new C186548qD(this, 48));
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public ArrayList createFeatureHolders() {
        C40811JTm c40811JTm;
        final FbUserSession fbUserSession = this.A01;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        ArrayList arrayList = new ArrayList(39);
        arrayList.add(AppstateFeatureFactory.CProxy.create());
        arrayList.add(ScreenShareFeatureFactory.CProxy.create(50, this.A0B, null));
        AudioModule audioModule = getAudioModule();
        if (audioModule != null) {
            arrayList.add(AudioModuleFeatureFactory.CProxy.create(audioModule, null, this.A0J));
        }
        arrayList.add(GridFeatureFactory.CProxy.create((GridProxy) this.A05.A00.get(), getGridOrderingParameters()));
        arrayList.add(VideoEffectCommunicationFeatureFactory.CProxy.create(false, false, (VideoEffectCommunicationProxy) this.A0A.A00.get()));
        arrayList.add(ViewFeatureFactory.CProxy.create((ViewProxy) this.A0D.getValue()));
        arrayList.add(CallInfoFeatureFactory.CProxy.create((CallInfoStore) this.A0E.getValue()));
        RaiseHandsProxy raiseHandsProxy = getRaiseHandsProxy();
        if (raiseHandsProxy != null) {
            arrayList.add(RaiseHandsFeatureFactory.CProxy.create(raiseHandsProxy));
        }
        ReactionsProxy reactionsProxy = getReactionsProxy();
        if (reactionsProxy != null) {
            arrayList.add(ReactionsFeatureFactory.CProxy.create(reactionsProxy));
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        arrayList.add(ConnectFunnelFeatureFactory.CProxy.create(getConnectFunnelProxy(), mobileConfigUnsafeContext.Ac4(36319802528120499L)));
        arrayList.add(DccFeatureFactory.CProxy.create());
        arrayList.add(ClientTransportMonitorFeatureFactory.CProxy.create((ClientTransportMonitorProxy) this.A02.A00.get()));
        arrayList.add(NetworkInfoFeatureFactory.CProxy.create((NetworkInfoProxy) this.A06.A00.get()));
        arrayList.add(LowBandwidthOptimizerFeatureFactory.CProxy.create((FbAnalyticsProxy) this.A04.A00.get()));
        if (mobileConfigUnsafeContext.Ac4(36320949287863286L) && (c40811JTm = this.A0G) != null && c40811JTm.A03) {
            arrayList.add(CodecAvatarStateSyncFeatureFactory.CProxy.create());
        }
        VideoScoreProxy videoScoreProxy = this.A0I;
        if (videoScoreProxy != null) {
            arrayList.add(VideoScoreFeatureFactory.CProxy.create(videoScoreProxy));
        }
        arrayList.add(MediaProcessingFeatureFactory.CProxy.create());
        arrayList.add(StarRatingFeatureFactory.CProxy.create(null, -1));
        arrayList.add(RealtimeSessionFeatureFactory.CProxy.create());
        arrayList.add(NetObjectFeatureFactory.CProxy.create());
        if (mobileConfigUnsafeContext.Ac4(36310722969142548L)) {
            arrayList.add(TrafficShapingFeatureFactory.CProxy.create(new TrafficShapingProxy(fbUserSession) { // from class: X.8Ox
                public final FbUserSession A00;

                {
                    C24750yX.A0G(fbUserSession, 1);
                    this.A00 = fbUserSession;
                }

                @Override // com.facebook.rsys.trafficshaping.gen.TrafficShapingProxy
                public void startQueueingTraffic() {
                    C59462ml c59462ml;
                    synchronized (AbstractC59452mj.A01) {
                        c59462ml = AbstractC59452mj.A00;
                    }
                    if (c59462ml != null) {
                        c59462ml.A00.pauseRtcQueue();
                    }
                }

                @Override // com.facebook.rsys.trafficshaping.gen.TrafficShapingProxy
                public void stopQueueingTraffic() {
                    C59462ml c59462ml;
                    synchronized (AbstractC59452mj.A01) {
                        c59462ml = AbstractC59452mj.A00;
                    }
                    if (c59462ml != null) {
                        c59462ml.A00.resumeRtcQueue();
                    }
                }
            }));
        }
        this.A09.A00.get();
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324402438100517L)) {
            arrayList.add(HdVideoFeatureFactory.CProxy.create(new HdVideoProxy() { // from class: X.8P0
                public final C273418w A00 = C273518x.A00(65663);

                @Override // com.facebook.rsys.hdvideo.gen.HdVideoProxy
                public boolean getHdVideoUserPreference() {
                    return ((FbSharedPreferences) this.A00.A00.get()).Ac7(AbstractC103204s7.A09, false);
                }

                @Override // com.facebook.rsys.hdvideo.gen.HdVideoProxy
                public void onVideoQualityChanged(Map map) {
                }

                @Override // com.facebook.rsys.hdvideo.gen.HdVideoProxy
                public void setApi(HdVideoApi hdVideoApi) {
                }
            }));
        }
        arrayList.add(DtmfFeatureFactory.CProxy.create());
        arrayList.add(WearableDeviceStateFeatureFactory.CProxy.create(null));
        return arrayList;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public AudioModule getAudioModule() {
        this.A09.A00.get();
        C24750yX.A0G(this.A01, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314575555011134L) || this.A0J) {
            return this.A0H;
        }
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public ClientTransportMonitorProxy getClientTransportMonitorProxy() {
        return (ClientTransportMonitorProxy) this.A02.A00.get();
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public ConnectFunnelProxy getConnectFunnelProxy() {
        AbstractC272018e.A05(68194);
        return new C8OO(this.A01, this.A0F);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public CountdownTimerProxy getCountdownTimerProxy() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public FbAnalyticsProxy getFbAnalyticsProxy() {
        return (FbAnalyticsProxy) C273418w.A0D(this.A04);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public GridOrderingParameters getGridOrderingParameters() {
        return new GridOrderingParameters(false, true, true, true, false, new GridDisplayEligibleStates(true, true), 7, 0);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public GridProxy getGridProxy() {
        return (GridProxy) C273418w.A0D(this.A05);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public LiveVideoProxy getLiveVideoProxy() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public LiveVideoStore getLiveVideoStore() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public MosaicGridParams getMosaicGridParams() {
        return new MosaicGridParams(false, AbstractC203159kI.A00(this.A0F));
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public MosaicGridProxy getMosaicGridProxy() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public NetworkInfoProxy getNetworkInfoProxy() {
        return (NetworkInfoProxy) C273418w.A0D(this.A06);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public RaiseHandsProxy getRaiseHandsProxy() {
        this.A09.A00.get();
        return (RaiseHandsProxy) this.A07.A00.get();
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public ReactionsProxy getReactionsProxy() {
        this.A03.A00.get();
        C24750yX.A0G(this.A01, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314575554224699L)) {
            return (ReactionsProxy) this.A08.A00.get();
        }
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public ScreenShareProxy getScreenShareProxy() {
        return this.A0B;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public StarRatingProxy getStarRatingProxy() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public SyncedClockProxy getSyncedClockProxy() {
        return null;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public VideoEffectCommunicationProxy getVideoEffectCommunicationProxy() {
        return (VideoEffectCommunicationProxy) C273418w.A0D(this.A0A);
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public VideoScoreProxy getVideoScoreProxy() {
        return this.A0I;
    }

    @Override // com.facebook.rsys.extensions.gen.CallClientContext
    public /* bridge */ /* synthetic */ ViewProxy getViewProxy() {
        return (ViewProxy) this.A0D.getValue();
    }
}
