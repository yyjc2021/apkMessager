package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AA5 implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A08(AA5.class, "photo_load_full_image_view");
    public static final String __redex_internal_original_name = "PhotoMessageRefreshLoader";
    public JMQ A00;
    public final C83343tv A03 = (C83343tv) C272118f.A01(32879);
    public final C2DT A01 = (C2DT) C272118f.A01(32785);
    public final C273418w A02 = C273518x.A00(16440);

    public final void A00(FbUserSession fbUserSession, MediaMessageItem mediaMessageItem) {
        Message messageAzZ;
        Message messageA03;
        String strAyR;
        C24750yX.A0G(fbUserSession, 1);
        if (mediaMessageItem == null || (messageAzZ = mediaMessageItem.AzZ()) == null || (messageA03 = ((C36611i3) C1C7.A05(fbUserSession, 16671)).A03(messageAzZ.A0V, messageAzZ.A1f)) == null || (strAyR = mediaMessageItem.AyR()) == null) {
            return;
        }
        ImmutableList immutableListA0E = this.A03.A0E(messageA03);
        C24750yX.A0C(immutableListA0E);
        C4GG c4ggA0e = C18N.A0e(immutableListA0E);
        while (c4ggA0e.hasNext()) {
            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0e.next();
            if (strAyR.equals(imageAttachmentData.A0C)) {
                if (C24750yX.areEqual(imageAttachmentData.A06.A02, mediaMessageItem.AsZ())) {
                    return;
                }
                DefaultPhotoMessageItem defaultPhotoMessageItem = new DefaultPhotoMessageItem(imageAttachmentData, messageA03);
                C2F8 c2f8A01 = C2F8.A01(defaultPhotoMessageItem.A02.A0G);
                c2f8A01.A0J = true;
                this.A01.A0B(c2f8A01.A04(), A04).DDv(new C37848Hyn(2, AbstractC29061Hl.A02(fbUserSession, 66938), defaultPhotoMessageItem, this), C273418w.A0E(this.A02));
                return;
            }
        }
    }
}
