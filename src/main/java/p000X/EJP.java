package p000X;

import android.net.Uri;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public abstract class EJP {
    public static final C2CD A00(ImageAttachmentData imageAttachmentData) {
        Uri uri;
        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
        if (imageAttachmentUris == null || (uri = imageAttachmentUris.A04) == null || imageAttachmentData.A07 == C8VT.MP4) {
            return null;
        }
        C2F8 c2f8A01 = C2F8.A01(uri);
        C2CA c2ca = new C2CA();
        c2ca.A08 = true;
        c2f8A01.A04 = new C2C8(c2ca);
        return c2f8A01.A04();
    }

    public static final C2CD[] A01(ImageAttachmentData imageAttachmentData) {
        Uri uri;
        C2CD c2cdA00;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(imageAttachmentData, 0);
        MediaResource mediaResource = imageAttachmentData.A09;
        if (mediaResource != null) {
            C2CD c2cdA002 = C2CD.A00(mediaResource.A0G);
            if (c2cdA002 != null) {
                arrayListA0v.add(c2cdA002);
            }
            MediaResource mediaResource2 = mediaResource.A0S;
            if (mediaResource2 != null && (c2cdA00 = C2CD.A00(mediaResource2.A0G)) != null) {
                arrayListA0v.add(c2cdA00);
            }
        }
        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
        if (imageAttachmentUris != null && (uri = imageAttachmentUris.A02) != null && imageAttachmentData.A07 != C8VT.MP4) {
            C2F8 c2f8A01 = C2F8.A01(uri);
            C2CA c2ca = new C2CA();
            c2ca.A08 = true;
            c2f8A01.A04 = new C2C8(c2ca);
            arrayListA0v.add(c2f8A01.A04());
        }
        ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A06;
        if (imageAttachmentUris2 != null) {
            arrayListA0v.add(C2F8.A01(imageAttachmentUris2.A02).A04());
        }
        return (C2CD[]) arrayListA0v.toArray(new C2CD[0]);
    }
}
