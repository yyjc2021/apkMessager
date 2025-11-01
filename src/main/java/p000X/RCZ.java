package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;
import com.facebook.rsys.videorender.gen.VideoRenderItem;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Participant;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RCZ implements IHeraCallEngineStateListener.IPeerVideoStreamListener {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public RCZ(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.IPeerVideoStreamListener
    public void onPeerVideoStarted(Participant participant) {
        VideoRenderSurface videoRenderSurface;
        C24750yX.A0G(participant, 0);
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("Hera.MsgrPluginImpl", "Peer video started");
        String str = participant.id_;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        AppLinksTransportProvider appLinksTransportProvider = heraMessengerPluginImplementation.A03;
        if (appLinksTransportProvider != null) {
            appLinksTransportProvider.maybeRequestLinkSwitchToWifiDirectForPeerVideo();
        }
        Transport transport = heraMessengerPluginImplementation.A09;
        if (transport != null) {
            transport.A09();
        }
        C51258Ook c51258Ook = heraMessengerPluginImplementation.A0N.A01;
        C24750yX.A0K(c51258Ook, "null cannot be cast to non-null type com.facebook.messaging.wearable.plugins.hera.video.HeraMessengerVideoRenderProxy");
        if (C18N.A1X(C4e7.A00(), 36323509084901645L)) {
            companion.m486w("Hera.MsgrPluginImpl", "Peer video started: use RpSdk peer video render scheme", (Throwable) null);
            C24750yX.A0F(str);
            C24750yX.A0G(str, 0);
            Map map = c51258Ook.A01;
            Object c54501R8j = map.get(str);
            if (c54501R8j == null) {
                c54501R8j = new C54501R8j(c51258Ook);
                map.put(str, c54501R8j);
            }
            C54501R8j c54501R8j2 = (C54501R8j) c54501R8j;
            if (c54501R8j2 == null || (videoRenderSurface = heraMessengerPluginImplementation.A02) == null) {
                return;
            }
            videoRenderSurface.addRenderItem(new VideoRenderItem(new StreamInfo(1, null), new P4T(heraMessengerPluginImplementation, c54501R8j2), str, 0));
            companion.m481e("Hera.MsgrPluginImpl", "RenderSurface does not exist, can not render peer video", new String[0]);
            companion.m481e("Hera.MsgrPluginImpl", "Fail to get renderTarget for user, can't render peer video", new String[0]);
            return;
        }
        companion.m486w("Hera.MsgrPluginImpl", "Peer video started: use videoRenderProxy for peer video render scheme", (Throwable) null);
        C24750yX.A0F(str);
        C24750yX.A0G(str, 0);
        Map map2 = c51258Ook.A01;
        Object c54501R8j3 = map2.get(str);
        if (c54501R8j3 == null) {
            c54501R8j3 = new C54501R8j(c51258Ook);
            map2.put(str, c54501R8j3);
        }
        C54501R8j c54501R8j4 = (C54501R8j) c54501R8j3;
        if (c54501R8j4 != null) {
            if (c51258Ook.A00) {
                VideoRenderApi videoRenderApi = ((P4V) c51258Ook).A00;
                AnonymousClass066.A01(videoRenderApi, "VideoRenderProxy setApi must be called");
                if (videoRenderApi != null) {
                    P4U p4u = new P4U(heraMessengerPluginImplementation, c51258Ook, c54501R8j4);
                    videoRenderApi.setRenderTarget(str, c54501R8j4, new StreamInfo(1, null), p4u);
                    heraMessengerPluginImplementation.A0S.put(str, p4u);
                    return;
                }
            }
            companion.m486w("Hera.MsgrPluginImpl", "Not setting renderTarget: Missing videoRenderApi.", (Throwable) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.IPeerVideoStreamListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPeerVideoStopped(Participant participant) {
        Throwable th;
        String str;
        RsysBridge rsysBridge;
        C24750yX.A0G(participant, 0);
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("Hera.MsgrPluginImpl", "Peer video stopped");
        String str2 = participant.id_;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        C51258Ook c51258Ook = heraMessengerPluginImplementation.A0N.A01;
        C24750yX.A0K(c51258Ook, "null cannot be cast to non-null type com.facebook.messaging.wearable.plugins.hera.video.HeraMessengerVideoRenderProxy");
        C24750yX.A0F(str2);
        C24750yX.A0G(str2, 0);
        Object obj = c51258Ook.A01.get(str2);
        if (obj != null) {
            if (c51258Ook.A00) {
                VideoRenderApi videoRenderApi = ((P4V) c51258Ook).A00;
                AnonymousClass066.A01(videoRenderApi, "VideoRenderProxy setApi must be called");
                if (videoRenderApi != null) {
                    VideoRenderFrameCallback videoRenderFrameCallback = (VideoRenderFrameCallback) heraMessengerPluginImplementation.A0S.remove(str2);
                    if (videoRenderFrameCallback == null) {
                        th = null;
                        str = "Not removing renderTarget: Missing videoRenderFrameCallback.";
                    } else {
                        videoRenderApi.removeRenderTarget(str2, obj, new StreamInfo(1, null), videoRenderFrameCallback);
                        String str3 = heraMessengerPluginImplementation.A0B;
                        if (str3 != null && (rsysBridge = heraMessengerPluginImplementation.A00) != null) {
                            rsysBridge.A05(str3, false);
                            return;
                        } else {
                            th = null;
                            str = "currentCallId is null";
                        }
                    }
                } else {
                    th = null;
                    str = "Not removing renderTarget: Missing videoRenderApi.";
                }
            }
            companion.m486w("Hera.MsgrPluginImpl", str, th);
        }
    }
}
