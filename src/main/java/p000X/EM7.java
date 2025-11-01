package p000X;

import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stash.core.Stash;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EM7 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$startUpdateVideoPlayer$critPathTask$1";
    public final /* synthetic */ C138126dU A00;
    public final /* synthetic */ boolean A01;

    public EM7(C138126dU c138126dU, boolean z) {
        this.A00 = c138126dU;
        this.A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IllegalArgumentException {
        boolean z;
        VideoDataSource videoDataSourceA00;
        ThreadSummary threadSummary;
        Long l;
        boolean zEquals;
        C181488gO c181488gO;
        ThreadSummary threadSummary2;
        Capabilities capabilities;
        ThreadKey threadKey;
        byte[] resourceToMemory;
        int iA01;
        C138126dU c138126dU = this.A00;
        boolean z2 = this.A01;
        CallerContext callerContext = C138126dU.A1h;
        String str = "threadViewRichPlayer";
        if (c138126dU.A0S == null || c138126dU.A0Z == null) {
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer != null) {
                threadViewVideoAttachmentRichPlayer.A05.Cgd(EnumC105054wK.A24);
                if (z2) {
                    C138126dU.A0K(c138126dU);
                    return;
                }
                return;
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = c138126dU.A0o;
        if (threadViewVideoAttachmentRichPlayer2 != null) {
            RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer2.A05;
            boolean z3 = false;
            if (!richVideoPlayer.isPlaying()) {
                z = false;
                if (richVideoPlayer.Bbl()) {
                }
                int iAhp = richVideoPlayer.Ahp();
                boolean zBZT = richVideoPlayer.BZT();
                VideoAttachmentData videoAttachmentData = c138126dU.A0S;
                C24750yX.A0F(videoAttachmentData);
                videoDataSourceA00 = videoAttachmentData.A00();
                if (videoDataSourceA00 != null) {
                    if (c138126dU.A0X != null) {
                        C45V c45vA00 = C4NU.A00(videoDataSourceA00);
                        XMACacheData xMACacheData = c138126dU.A0X;
                        C24750yX.A0F(xMACacheData);
                        c45vA00.A07 = xMACacheData.dashManifest;
                        XMACacheData xMACacheData2 = c138126dU.A0X;
                        C24750yX.A0F(xMACacheData2);
                        String str2 = xMACacheData2.progressiveUrl;
                        Uri uri = C0CP.A00;
                        c45vA00.A03 = str2 != null ? Uri.parse(str2) : null;
                        videoDataSourceA00 = new VideoDataSource(c45vA00);
                    }
                    VideoAttachmentData videoAttachmentData2 = c138126dU.A0S;
                    C24750yX.A0F(videoAttachmentData2);
                    MediaResource mediaResource = videoAttachmentData2.A0I;
                    if (mediaResource != null) {
                        C45V c45vA002 = C4NU.A00(videoDataSourceA00);
                        c45vA002.A07 = mediaResource.A0o;
                        videoDataSourceA00 = new VideoDataSource(c45vA002);
                    }
                    String str3 = videoDataSourceA00.A0B;
                    if (str3 != null) {
                        if (c138126dU.A0I == null) {
                            str = "fbUserSession";
                        } else if (C157987b0.A01(str3)) {
                            C45V c45vA003 = C4NU.A00(videoDataSourceA00);
                            c45vA003.A07 = null;
                            videoDataSourceA00 = new VideoDataSource(c45vA003);
                        }
                    }
                    if (mediaResource != null) {
                        boolean z4 = mediaResource.A18;
                        C6J1 c6j1 = new C6J1();
                        c6j1.A0Z = videoDataSourceA00;
                        VideoAttachmentData videoAttachmentData3 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData3);
                        c6j1.A03(videoAttachmentData3.A0K);
                        VideoAttachmentData videoAttachmentData4 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData4);
                        c6j1.A0n = videoAttachmentData4.A0N;
                        VideoAttachmentData videoAttachmentData5 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData5);
                        c6j1.A0N = videoAttachmentData5.A04;
                        VideoAttachmentData videoAttachmentData6 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData6);
                        c6j1.A0L = videoAttachmentData6.A0B;
                        VideoAttachmentData videoAttachmentData7 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData7);
                        c6j1.A04 = videoAttachmentData7.A05;
                        c6j1.A2A = true;
                        Message message = c138126dU.A0Z;
                        C24750yX.A0F(message);
                        c6j1.A1q = AnonymousClass001.A1S(message.A09);
                        c6j1.A0a = z4 ? C6J3.VIDEO_ONLY : C6J3.AUDIO_VIDEO;
                        C138256dh c138256dh = c138126dU.A0q;
                        if (c138256dh != null) {
                            Message message2 = c138126dU.A0Z;
                            VideoPlayerParams videoPlayerParams = c138126dU.A10;
                            if (message2 != null && (threadKey = message2.A0V) != null && videoPlayerParams != null) {
                                String str4 = videoPlayerParams.A0u;
                                Stash stashA00 = C138256dh.A00(c138256dh);
                                if (stashA00 != null) {
                                    try {
                                        resourceToMemory = stashA00.readResourceToMemory(str4);
                                    } catch (IOException e) {
                                        C18960nH.A05(C138256dh.class, "Failed to read from cache", e);
                                    }
                                    if (resourceToMemory != null) {
                                        new String(resourceToMemory, AnonymousClass062.A05);
                                    } else {
                                        String strA14 = AbstractC93734aB.A14(threadKey);
                                        Map map = C138256dh.A04;
                                        if (map.containsKey(strA14)) {
                                            Object obj = map.get(strA14);
                                            C24750yX.A0F(obj);
                                            iA01 = AnonymousClass001.A01(obj);
                                        } else {
                                            iA01 = 0;
                                        }
                                        int i = iA01 + 1;
                                        if (i <= 10) {
                                            C18N.A1N(strA14, map, i);
                                            z3 = true;
                                        }
                                    }
                                }
                            }
                        }
                        c6j1.A1h = z3;
                        c6j1.A02(EnumC132026Jf.A03, TraceFieldType.TransportType);
                        VideoAttachmentData videoAttachmentData8 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData8);
                        if (videoAttachmentData8.A0R || ((c181488gO = c138126dU.A0s) != null && (threadSummary2 = c181488gO.A05) != null && (capabilities = threadSummary2.A13) != null && capabilities.A00(136) && c138126dU.A1b.A03)) {
                            c6j1.A27 = true;
                            c6j1.A0C = 3;
                        }
                        if (C138126dU.A0P(c138126dU)) {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            Uri uri2 = videoDataSourceA00.A07;
                            String strValueOf = uri2 != null ? String.valueOf(uri2) : "";
                            if (strValueOf.length() == 0) {
                                zEquals = false;
                            } else {
                                mediaMetadataRetriever.setDataSource(strValueOf);
                                zEquals = "yes".equals(mediaMetadataRetriever.extractMetadata(16));
                            }
                            RichVideoPlayer richVideoPlayer2 = c138126dU.A11;
                            if (zEquals) {
                                C24750yX.A0F(richVideoPlayer2);
                                C138606eO c138606eO = c138126dU.A0c;
                                C24750yX.A0F(c138606eO);
                                richVideoPlayer2.A0R(c138606eO);
                            } else {
                                C24750yX.A0F(richVideoPlayer2);
                                richVideoPlayer2.A0T(C138606eO.class);
                            }
                        }
                        if (C138126dU.A0O(c138126dU)) {
                            RichVideoPlayer richVideoPlayer3 = c138126dU.A11;
                            C24750yX.A0F(richVideoPlayer3);
                            richVideoPlayer3.A0T(C138606eO.class);
                        }
                        C181488gO c181488gO2 = c138126dU.A0s;
                        if (c181488gO2 != null && (threadSummary = c181488gO2.A05) != null && (l = threadSummary.A1Y) != null) {
                            c6j1.A02(String.valueOf(l), "thread_id");
                        }
                        VideoPlayerParams videoPlayerParams2 = new VideoPlayerParams(c6j1);
                        c138126dU.A10 = videoPlayerParams2;
                        CallerContext callerContext2 = C138126dU.A1h;
                        PlayerOrigin playerOrigin = videoPlayerParams2.A1l ? PlayerOrigin.A0d : PlayerOrigin.A0a;
                        Message message3 = c138126dU.A0Z;
                        C2CD c2cdA04 = null;
                        if (message3 != null) {
                            Object objA09 = AbstractC53412Zr.A09(message3.A18, null);
                            C24750yX.A0C(objA09);
                            MediaResource mediaResource2 = (MediaResource) objA09;
                            Uri uri3 = mediaResource2.A0E;
                            if (uri3 != null) {
                                C2F8 c2f8A01 = C2F8.A01(uri3);
                                c2f8A01.A0C = IEK.A00(mediaResource2);
                                c2cdA04 = c2f8A01.A04();
                            }
                        }
                        VideoAttachmentData videoAttachmentData9 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData9);
                        int i2 = videoAttachmentData9.A0C;
                        VideoAttachmentData videoAttachmentData10 = c138126dU.A0S;
                        C24750yX.A0F(videoAttachmentData10);
                        int i3 = videoAttachmentData10.A08;
                        C24750yX.A0G(callerContext2, 0);
                        richVideoPlayer.A0O(playerOrigin);
                        double d = i3 == 0 ? 1.0d : i2 / i3;
                        C6J8 c6j8 = new C6J8(threadViewVideoAttachmentRichPlayer2.A00);
                        c6j8.A02 = videoPlayerParams2;
                        c6j8.A00 = d;
                        c6j8.A01 = callerContext2;
                        if (c2cdA04 != null) {
                            c6j8.A04(c2cdA04, AbstractC165597oP.A00(67));
                        }
                        if (richVideoPlayer.isPlaying()) {
                            richVideoPlayer.Cgd(EnumC105054wK.A24);
                        }
                        richVideoPlayer.A0J();
                        richVideoPlayer.A0P(c6j8.A01());
                        EnumC105054wK enumC105054wK = EnumC105054wK.A24;
                        richVideoPlayer.D1c(enumC105054wK, false);
                        if (z) {
                            richVideoPlayer.Cub(enumC105054wK, iAhp);
                            richVideoPlayer.ChJ(enumC105054wK);
                            richVideoPlayer.D1c(enumC105054wK, zBZT);
                        }
                    }
                }
                if (z2) {
                }
            }
            z = true;
            int iAhp2 = richVideoPlayer.Ahp();
            boolean zBZT2 = richVideoPlayer.BZT();
            VideoAttachmentData videoAttachmentData11 = c138126dU.A0S;
            C24750yX.A0F(videoAttachmentData11);
            videoDataSourceA00 = videoAttachmentData11.A00();
            if (videoDataSourceA00 != null) {
            }
            if (z2) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
