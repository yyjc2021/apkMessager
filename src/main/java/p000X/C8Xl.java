package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;

/* renamed from: X.8Xl, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Xl {
    public final C177908Xm A00;

    public C8Xl(Context context, FbUserSession fbUserSession, C127185yz c127185yz, ImageAttachmentData imageAttachmentData, C8W2 c8w2, C181488gO c181488gO, String str, int i) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C177908Xm(context, fbUserSession, c127185yz, imageAttachmentData, c8w2, c181488gO, i);
    }
}
