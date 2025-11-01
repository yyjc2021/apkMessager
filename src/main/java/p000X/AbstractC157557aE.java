package p000X;

import android.net.Uri;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;

/* renamed from: X.7aE */
/* loaded from: classes4.dex */
public abstract class AbstractC157557aE {
    public static final MediaResource A00(ImageAttachmentData imageAttachmentData, Message message) {
        C24750yX.A0I(imageAttachmentData, message);
        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
        if (imageAttachmentUris == null || imageAttachmentData.A07 == C8VT.MP4) {
            imageAttachmentUris = imageAttachmentData.A06;
        }
        Uri uri = imageAttachmentUris.A02;
        String str = imageAttachmentData.A0C;
        MediaUploadResult mediaUploadResult = new MediaUploadResult(str);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A02();
        c5vsA00.A06(C5VT.A03);
        c5vsA00.A0x = imageAttachmentData.A0D;
        C24750yX.A0F(uri);
        c5vsA00.A03(uri);
        ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A06;
        Uri uri2 = imageAttachmentUris2.A04;
        if (uri2 == null && (uri2 = imageAttachmentUris2.A03) == null) {
            uri2 = imageAttachmentUris2.A01;
        }
        c5vsA00.A0F = uri2;
        c5vsA00.A0U = mediaUploadResult;
        c5vsA00.A00 = imageAttachmentData.A02;
        c5vsA00.A04 = imageAttachmentData.A03;
        c5vsA00.A06 = message.A05;
        c5vsA00.A0K = message.A0V;
        C4GG c4ggA0e = C18N.A0e(message.A10);
        while (c4ggA0e.hasNext()) {
            Attachment attachment = (Attachment) c4ggA0e.next();
            if (C24750yX.areEqual(attachment.A0H, str)) {
                c5vsA00.A0o = attachment.A0E;
                c5vsA00.A0y = attachment.A0P;
            }
        }
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            c5vsA00.A0b = highlightsTabMetadata;
        }
        return AbstractC93734aB.A0p(c5vsA00);
    }

    public static final MediaResource A01(VideoAttachmentData videoAttachmentData, Message message) {
        C24750yX.A0G(message, 1);
        VideoDataSource videoDataSourceA00 = videoAttachmentData.A00();
        if (videoDataSourceA00 == null || videoDataSourceA00.A07 == null) {
            return null;
        }
        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(C5VY.A0P, C5VZ.A06);
        VideoDataSource videoDataSourceA002 = videoAttachmentData.A00();
        C24750yX.A0F(videoDataSourceA002);
        Uri uri = videoDataSourceA002.A07;
        String str = videoAttachmentData.A0K;
        MediaUploadResult mediaUploadResult = new MediaUploadResult(str);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A07(C5VO.A0I);
        c5vsA00.A0Z = mediaResourceSendSource;
        C24750yX.A0F(uri);
        c5vsA00.A03(uri);
        c5vsA00.A0F = videoAttachmentData.A0F;
        c5vsA00.A0U = mediaUploadResult;
        c5vsA00.A06 = message.A05;
        c5vsA00.A0K = message.A0V;
        C4GG c4ggA0e = C18N.A0e(message.A10);
        while (c4ggA0e.hasNext()) {
            Attachment attachment = (Attachment) c4ggA0e.next();
            if (C24750yX.areEqual(attachment.A0H, str)) {
                c5vsA00.A0o = attachment.A0E;
                c5vsA00.A0y = attachment.A0P;
            }
        }
        return AbstractC93734aB.A0p(c5vsA00);
    }
}
