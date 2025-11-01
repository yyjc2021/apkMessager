package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;

/* renamed from: X.8XV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XV {
    public final C8XW A00;

    public C8XV(ImageAttachmentData imageAttachmentData, C181488gO c181488gO, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8XW(imageAttachmentData, c181488gO);
    }
}
