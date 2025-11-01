package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.ELl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30402ELl {
    public static EnumC55022cq A00(MediaResource mediaResource) {
        C5VT c5vt = mediaResource.A0P;
        return c5vt.A00() ? EnumC55022cq.QUICKCAM : c5vt.isVideoMailSource ? EnumC55022cq.VIDEO_MAIL : EnumC55022cq.VIDEO_ATTACHMENT;
    }
}
