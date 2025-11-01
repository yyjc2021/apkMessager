package p000X;

import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;

/* renamed from: X.3su */
/* loaded from: classes3.dex */
public final class C82903su {
    public static boolean A00(Attachment attachment) {
        ImageData imageData = attachment.A07;
        return (imageData == null || imageData.A02 == null) ? false : true;
    }

    public static boolean A01(Attachment attachment) {
        String str = attachment.A0N;
        return str != null && str.startsWith("image/");
    }
}
