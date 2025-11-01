package p000X;

import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageUrl;

/* renamed from: X.6Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC131116Eu {
    public static String A00(AttachmentImageMap attachmentImageMap, String str) {
        String str2;
        StringBuilder sbA0l = AnonymousClass001.A0l(200);
        sbA0l.append("Message ID: ");
        sbA0l.append(str);
        sbA0l.append('\n');
        for (C2d6 c2d6 : C2d6.values()) {
            ImageUrl imageUrlA00 = attachmentImageMap.A00(c2d6);
            if (imageUrlA00 == null) {
                sbA0l.append(c2d6.name());
                str2 = " - Not in the URL map\n";
            } else if (imageUrlA00.A02 == null) {
                sbA0l.append(c2d6.name());
                str2 = " - SRC is null for type\n";
            }
            sbA0l.append(str2);
        }
        return sbA0l.toString();
    }

    public static boolean A01(AttachmentImageMap attachmentImageMap) {
        ImageUrl imageUrlA00;
        for (C2d6 c2d6 : C2d6.values()) {
            if (c2d6 != C2d6.A01 && ((imageUrlA00 = attachmentImageMap.A00(c2d6)) == null || imageUrlA00.A02 == null)) {
                return false;
            }
        }
        return true;
    }
}
