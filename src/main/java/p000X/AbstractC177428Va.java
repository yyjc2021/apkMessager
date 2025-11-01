package p000X;

import android.net.Uri;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC177428Va {
    @NeverInline
    public static final boolean A00(Uri uri) {
        String path;
        return C24750yX.A03(uri).endsWith(".mp4") && uri.getPath() != null && (path = uri.getPath()) != null && AnonymousClass001.A1V(path);
    }

    public static final boolean A01(ImageAttachmentData imageAttachmentData) {
        C24750yX.A0G(imageAttachmentData, 0);
        MediaResource mediaResource = imageAttachmentData.A09;
        if ((mediaResource != null ? mediaResource.A0R : null) == C5VO.A03 && mediaResource != null && A00(mediaResource.A0G)) {
            return true;
        }
        return imageAttachmentData.A07 == C8VT.MP4 && imageAttachmentData.A05 != null;
    }
}
