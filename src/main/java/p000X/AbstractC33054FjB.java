package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjB */
/* loaded from: classes7.dex */
public abstract class AbstractC33054FjB {
    public static final IPH A00(FbUserSession fbUserSession, C41681s6 c41681s6, EGI egi, C64M c64m) {
        StoryBackgroundInfo storyBackgroundInfo;
        C2CD c2cdA00;
        MontageBucketPreview montageBucketPreview = egi.A02;
        if (montageBucketPreview == null) {
            return null;
        }
        Context context = c41681s6.A0C;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        MontageCard montageCard = montageBucketPreview.A04;
        VideoAttachmentData videoAttachmentDataA00 = c64m.A00(fbUserSession, montageCard);
        if (videoAttachmentDataA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iMin = (int) Math.min(3000.0d, videoAttachmentDataA00.A04);
        C6J1 c6j1 = new C6J1();
        VideoDataSource videoDataSourceA00 = videoAttachmentDataA00.A00();
        if (videoDataSourceA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c6j1.A0Z = videoDataSourceA00;
        c6j1.A03(videoAttachmentDataA00.A0K);
        c6j1.A27 = true;
        c6j1.A0F = iMin;
        c6j1.A0E = iMin;
        c6j1.A1n = true;
        c6j1.A2E = C18N.A1X(C1CO.A03(), 72341895103258508L);
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = videoAttachmentDataA00.A0C / videoAttachmentDataA00.A08;
        Uri uri = videoAttachmentDataA00.A0F;
        if (uri != null && (c2cdA00 = C2CD.A00(uri)) != null) {
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "CoverImageParamsKey", (Object) c2cdA00);
            Map map = c6j8.A08;
            map.clear();
            map.putAll(immutableMapM424of);
        }
        C6J9 c6j9A01 = c6j8.A01();
        int color = context.getColor(C01872._name_removed__res_0x7f1802a7);
        MontageMetadata montageMetadata = montageCard.A0A;
        if (montageMetadata != null && (storyBackgroundInfo = montageMetadata.A03) != null) {
            color = C0DG.A03(C18N.A0w(storyBackgroundInfo.A00, 0), color);
        }
        boolean z = egi.A07;
        IPH iph = new IPH();
        iph.A02 = c6j9A01;
        iph.A00 = dimensionPixelSize;
        iph.A03 = z;
        iph.A01 = color;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iph;
    }
}
