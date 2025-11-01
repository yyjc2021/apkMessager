package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: X.JXs */
/* loaded from: classes8.dex */
public final class C40915JXs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    public static final C53778Qax A00(String str, long j) {
        C53897QiD c53897QiD = new C53897QiD(AnonymousClass001.A0G(str));
        c53897QiD.A02 = TimeUnit.MILLISECONDS.toMicros(j);
        C52891PvD c52891PvDA00 = c53897QiD.A00();
        C53936QjG c53936QjG = new C53936QjG(PfR.A05, 0L);
        c53936QjG.A03(c52891PvDA00);
        return new C53778Qax(c53936QjG);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C54044Qmv A01(C53383QEu c53383QEu, MediaResource mediaResource, String str, boolean z) throws Exception {
        boolean z2;
        C53778Qax c53778QaxA00;
        C0M4 c0m4;
        long j;
        int[] iArr;
        String path;
        C24750yX.A0G(c53383QEu, 2);
        C53763Qaa c53763Qaa = new C53763Qaa();
        MusicData musicData = mediaResource.A0L;
        if (musicData != null) {
            z2 = mediaResource.A0R == C5VO.A0G;
        }
        if (!z2 && !C5VN.A05(mediaResource)) {
            File fileA0G = AnonymousClass001.A0G(str);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    j = strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : 0L;
                } catch (IllegalArgumentException e) {
                    C18960nH.A0Q("MessengerVideoLiteMediaCompositionFactory", e, "Unable to set data source for video file");
                    mediaMetadataRetriever.release();
                    j = 0;
                }
                boolean zA07 = C5VN.A07(mediaResource);
                long j2 = zA07 ? mediaResource.A02 : 0;
                if (zA07) {
                    j = mediaResource.A01;
                }
                C53897QiD c53897QiD = new C53897QiD(fileA0G);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c53897QiD.A03 = new C51764P1g(timeUnit, j2, j);
                C52891PvD c52891PvDA00 = c53897QiD.A00();
                PfR pfR = PfR.A05;
                C53936QjG c53936QjG = new C53936QjG(pfR, "main", 0L);
                c53936QjG.A03(c52891PvDA00);
                VideoTranscodeParams videoTranscodeParams = mediaResource.A0W;
                if (videoTranscodeParams != null) {
                    C273418w.A0G(this.A02);
                    if (C18N.A1X(C1CO.A05(this.A01), 72341328168360727L)) {
                        c53936QjG.A04(new C53906QiN(new C51764P1g(timeUnit, -1L, -1L), new P6X(videoTranscodeParams.A00, videoTranscodeParams.A03, videoTranscodeParams.A02, videoTranscodeParams.A01, 1.0f, false, true)));
                    }
                }
                c53763Qaa.A04(new C53778Qax(c53936QjG));
                if (videoTranscodeParams != null && (iArr = videoTranscodeParams.A05) != null) {
                    P6Q p6q = new P6Q(AbstractC41810Jo3.A00(iArr[0], iArr[1]));
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 0);
                    p6q.A02 = num;
                    c53763Qaa.A03(pfR, p6q, "gradient_filter_id");
                    MessengerIgluFilter messengerIgluFilter = videoTranscodeParams.A04;
                    if (messengerIgluFilter != null && messengerIgluFilter != MessengerIgluFilter.A0A) {
                        c53763Qaa.A03(pfR, new P6Q(AbstractC41810Jo3.A01(messengerIgluFilter.filterId)), "swipe_filter_id");
                    }
                    if (!mediaResource.A18 && !z) {
                        AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A02, 0L), c52891PvDA00);
                    }
                    Uri uri = mediaResource.A0E;
                    if (uri != null && (path = uri.getPath()) != null) {
                        c53778QaxA00 = A00(path, j - j2);
                    }
                }
                if (z && musicData != null) {
                    try {
                        c0m4 = c53383QEu.A00.A00;
                        C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_download_start");
                        File fileA01 = ((N22) AbstractC29061Hl.A06(this.A01, 114893)).A01("music", ".mp4");
                        try {
                            C41873Jqt.A00(this.A00, C0C4.A04(musicData.A0A), fileA01);
                            C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_download_success");
                            long j3 = mediaResource.A0B;
                            long j4 = mediaResource.A0A;
                            C53897QiD c53897QiD2 = new C53897QiD(fileA01);
                            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                            c53897QiD2.A03 = new C51764P1g(timeUnit2, j3, j4);
                            AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A02, "audio", timeUnit2.toMicros(0L)), c53897QiD2.A00());
                        } catch (IOException e2) {
                            C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_download_failed");
                            C18960nH.A0Q("MessengerVideoLiteMediaCompositionFactory", e2, "Unable to download music file");
                            throw new C52312PkR(null, null, "Unable to download music file", Collections.emptyMap(), 0, 0L, false, false);
                        }
                    } catch (Exception e3) {
                        C18960nH.A0Q("MessengerVideoLiteMediaCompositionFactory", e3, "Unable to make mediaComposition for music");
                        throw e3;
                    }
                }
                return new C54044Qmv(c53763Qaa);
            } finally {
                mediaMetadataRetriever.release();
            }
        }
        c53778QaxA00 = A00(str, 15000L);
        c53763Qaa.A04(c53778QaxA00);
        if (z) {
            c0m4 = c53383QEu.A00.A00;
            C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_download_start");
            File fileA012 = ((N22) AbstractC29061Hl.A06(this.A01, 114893)).A01("music", ".mp4");
            C41873Jqt.A00(this.A00, C0C4.A04(musicData.A0A), fileA012);
            C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_download_success");
            long j32 = mediaResource.A0B;
            long j42 = mediaResource.A0A;
            C53897QiD c53897QiD22 = new C53897QiD(fileA012);
            TimeUnit timeUnit22 = TimeUnit.MILLISECONDS;
            c53897QiD22.A03 = new C51764P1g(timeUnit22, j32, j42);
            AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A02, "audio", timeUnit22.toMicros(0L)), c53897QiD22.A00());
        }
        return new C54044Qmv(c53763Qaa);
    }

    public final RBS A02() {
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A01;
        QXN qxn = new QXN(null, null, C18N.A1X(C1CO.A03(), 72341328169147167L), false, null, null, 1.0f, false, true, false, C18N.A1X(C1CO.A05(fbUserSession), 72341328168360727L));
        Context context = this.A00;
        return QSi.A01(context, qxn, new C51680OxZ(context, fbUserSession, qxn));
    }
}
