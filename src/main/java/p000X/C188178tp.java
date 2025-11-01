package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.8tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188178tp {
    public static final C188178tp A00 = new C188178tp();

    public static final VideoDataSource A00(C6BA c6ba, VideoAttachment videoAttachment) {
        VideoDataSource videoDataSource = null;
        if (videoAttachment != null) {
            boolean zA02 = A00.A02(c6ba, videoAttachment);
            C4GG c4ggA0e = C18N.A0e(videoAttachment.A00());
            while (c4ggA0e.hasNext()) {
                VideoDataSource videoDataSource2 = (VideoDataSource) c4ggA0e.next();
                C24750yX.A0F(videoDataSource2);
                if (A01(c6ba, videoDataSource2)) {
                    if (!zA02) {
                        return videoDataSource2;
                    }
                } else if (videoDataSource == null) {
                    videoDataSource = videoDataSource2;
                }
            }
        }
        return videoDataSource;
    }

    public static final boolean A01(C6BA c6ba, VideoDataSource videoDataSource) {
        if (videoDataSource.A08 != C4DM.A03) {
            return false;
        }
        String strValueOf = String.valueOf(videoDataSource.A07);
        return AnonymousClass001.A1U(C6E1.A00(AbstractC130916Dv.A00(new C188348uL(strValueOf, c6ba, 0), ZonePolicy.A0F), C0RG.A0E));
    }

    private final boolean A02(C6BA c6ba, VideoAttachment videoAttachment) {
        ImmutableList immutableListA00 = videoAttachment.A00();
        C24750yX.A0C(immutableListA00);
        if ((immutableListA00 instanceof Collection) && immutableListA00.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableListA00.iterator();
        while (it.hasNext()) {
            VideoDataSource videoDataSource = (VideoDataSource) it.next();
            if (videoDataSource == null) {
                C24750yX.A0F(videoDataSource);
            }
            if (videoDataSource.A08 != C4DM.A03 || !A01(c6ba, videoDataSource)) {
                MediaResource mediaResource = videoAttachment.A0E;
                return (mediaResource == null || mediaResource.A0X == null) ? false : true;
            }
        }
        return false;
    }

    public static final boolean A03(C6BA c6ba, VideoAttachment videoAttachment) {
        C24750yX.A0G(c6ba, 1);
        if (videoAttachment != null && !A00.A02(c6ba, videoAttachment)) {
            ImmutableList immutableListA00 = videoAttachment.A00();
            C24750yX.A0C(immutableListA00);
            if (!(immutableListA00 instanceof Collection) || !immutableListA00.isEmpty()) {
                Iterator<E> it = immutableListA00.iterator();
                while (it.hasNext()) {
                    VideoDataSource videoDataSource = (VideoDataSource) it.next();
                    C24750yX.A0F(videoDataSource);
                    if (A01(c6ba, videoDataSource)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
