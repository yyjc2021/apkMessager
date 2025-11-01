package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.8z6 */
/* loaded from: classes5.dex */
public final class C191088z6 {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C191088z6(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273518x.A00(49291);
        this.A01 = C273318u.A00(69455);
    }

    public final boolean A00(MontageCard montageCard, boolean z) {
        VideoDataSource videoDataSourceA00;
        C24750yX.A0G(montageCard, 0);
        if (AbstractC30354EJm.A03(montageCard)) {
            C0M4 c0m4 = this.A00.A00;
            if (((FbVpsController) c0m4.get()).A0L()) {
                VideoAttachmentData videoAttachmentDataA00 = ((C64M) C273418w.A0D(this.A01)).A00(this.A02, montageCard);
                if (videoAttachmentDataA00 != null && (videoDataSourceA00 = videoAttachmentDataA00.A00()) != null) {
                    C6J1 c6j1 = new C6J1();
                    c6j1.A0Z = videoDataSourceA00;
                    c6j1.A03(videoAttachmentDataA00.A0K);
                    c6j1.A0N = videoAttachmentDataA00.A04;
                    c6j1.A0L = videoAttachmentDataA00.A0B;
                    c6j1.A04 = videoAttachmentDataA00.A05;
                    c6j1.A06 = 2;
                    VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                    PlayerOrigin playerOrigin = PlayerOrigin.A0N;
                    try {
                        VideoDataSource videoDataSource = videoPlayerParams.A0a;
                        if (videoDataSource != null) {
                            Uri uri = videoDataSource.A07;
                            String str = videoPlayerParams.A0u;
                            String str2 = videoDataSource.A0B;
                            String str3 = playerOrigin.A00;
                            String str4 = playerOrigin.A01;
                            EnumC131996Jc enumC131996Jc = str2 == null ? EnumC131996Jc.PROGRESSIVE : EnumC131996Jc.DASH_VOD;
                            Map mapEmptyMap = Collections.emptyMap();
                            C131986Jb c131986Jb = new C131986Jb(uri, null, videoPlayerParams.A1U ? EnumC115985cs.GAMING : EnumC115985cs.GENERAL, enumC131996Jc, str, str2, str3, str4, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, C6J3.AUDIO_VIDEO.toString(), null, null, mapEmptyMap, -1, -1, videoPlayerParams.A0O, -1L, -1L, false, false, false, false, false, videoPlayerParams.A1M);
                            EnumC115975cr enumC115975cr = EnumC115975cr.UNKNOWN;
                            int i = videoPlayerParams.A0b.mValue;
                            C103414sZ c103414sZ = new C103414sZ();
                            Integer num = C0RG.A00;
                            C141926kT c141926kT = new C141926kT(AbstractC132006Jd.A00(null, null, new AudioFocusLossSettings(), enumC115975cr, c103414sZ, c131986Jb, null, null, null, num, null, "HeroPlayer", null, "", null, AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), 1.0f, -1.0f, videoPlayerParams.A06, -1, -1, -1, -1, videoPlayerParams.A0F, videoPlayerParams.A0G, -1, videoPlayerParams.A0I, videoPlayerParams.A0K, -1, -1, i, 0, 0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false), EnumC141916kS.UNSPECIFIED, z, false, false);
                            C115635cD c115635cDA08 = ((FbVpsController) c0m4.get()).A08();
                            if (c115635cDA08 != null) {
                                c115635cDA08.A0J(c141926kT);
                            }
                            return true;
                        }
                    } catch (Exception unused) {
                        C18960nH.A0F("FbHeroPlayerUtil", "failed to construct VideoPlayRequest");
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
