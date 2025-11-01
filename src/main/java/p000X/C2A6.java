package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2A6 */
/* loaded from: classes2.dex */
public final class C2A6 {
    public static final C0M4 A04 = new C271818c(16494);
    public final C40691qE A00 = (C40691qE) C272118f.A01(16691);
    public final C2A7 A02 = (C2A7) C272118f.A01(16759);
    public final C2AB A03 = (C2AB) AbstractC272018e.A05(16760);
    public final Set A01 = new HashSet();

    /* JADX WARN: Removed duplicated region for block: B:53:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2CD A00(ImageAttachmentData imageAttachmentData, Message message) {
        Uri uriA00;
        ImmutableMap immutableMap;
        String str;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311453112077532L)) {
            return null;
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311453112143069L)) {
            uriA00 = C0CP.A00(C01903.placeholder_bg);
        } else {
            Attachment attachment = (Attachment) AbstractC53412Zr.A09(message.A10, null);
            if (attachment == null || (immutableMap = attachment.A09) == null || !immutableMap.containsKey("blurred_image_url") || (str = (String) immutableMap.get("blurred_image_url")) == null) {
                ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
                if (imageAttachmentUris == null || imageAttachmentUris.A01 == null) {
                    ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A06;
                    uriA00 = imageAttachmentUris2.A00;
                    Uri uri = imageAttachmentUris2.A04;
                    if (uriA00 == null || (uri != null && uriA00.equals(uri))) {
                    }
                }
            } else {
                uriA00 = C0C4.A04(str);
            }
        }
        return C2F8.A01(uriA00).A04();
    }

    @NeverInline
    public boolean A01() {
        C40691qE c40691qE = this.A00;
        return c40691qE.A03() && c40691qE.A06("zero_messaging_stickers_placeholder");
    }

    public boolean A02(ImageAttachmentData imageAttachmentData, Integer num, boolean z) {
        if (z || imageAttachmentData == null || !A03(num)) {
            return false;
        }
        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
        return (imageAttachmentUris != null ? imageAttachmentUris.A01 : imageAttachmentData.A06.A00) != null;
    }

    public boolean A03(Integer num) {
        String str;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iIntValue = num.intValue();
        C40691qE c40691qE = this.A00;
        switch (iIntValue) {
            case 0:
                str = "semi_free_messenger_placeholder";
                break;
            case 1:
            default:
                str = "free_messenger_gif_placeholder";
                break;
            case 2:
                boolean zA06 = c40691qE.A06("free_messenger_video_placeholder");
                if (!zA06) {
                    return zA06;
                }
                C18N.A0V(A04).markerPoint(238950334, "passed_should_show");
                return zA06;
        }
        return c40691qE.A06(str);
    }
}
