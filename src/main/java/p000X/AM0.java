package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* loaded from: classes5.dex */
public final class AM0 implements InterfaceC22148AgY {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22148AgY
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4j(Message message) {
        String str;
        Attachment attachment;
        String str2;
        StickerPackMetadata stickerPackMetadata = message.A0w;
        C130826Dm c130826Dm = null;
        if (stickerPackMetadata != null && (str = stickerPackMetadata.A04) != null && (attachment = (Attachment) message.A10.get(0)) != null && attachment.A04 == EnumC55002cn.THIRD_PARTY_STICKER) {
            Resources system = Resources.getSystem();
            C24750yX.A0C(system);
            int iA03 = C0CS.A03(system, 120.0f);
            ImageUrl imageUrlA00 = attachment.A07.A03.A00(C2d6.A02);
            if (imageUrlA00 != null && (str2 = imageUrlA00.A02) != null) {
                c130826Dm = new C130826Dm();
                C130776Dg c130776Dg = new C130776Dg();
                c130776Dg.A00(str);
                c130776Dg.A0K = false;
                c130776Dg.A0C = C0RG.A01;
                String str3 = attachment.A0N;
                c130776Dg.A0F = str3;
                if (str3 == null) {
                    C2N6.A07(str3, "mimeType");
                    throw C0RU.createAndThrow();
                }
                c130776Dg.A02 = iA03;
                c130776Dg.A01 = iA03;
                c130776Dg.A0G = str2;
                c130776Dg.A04 = iA03;
                c130776Dg.A03 = iA03;
                c130776Dg.A0H = str2;
                c130776Dg.A0I = true;
                c130826Dm.A00 = new Photo(c130776Dg);
            }
        }
        return c130826Dm;
    }

    @Override // p000X.InterfaceC22148AgY
    public boolean BVP(Message message) {
        String str;
        StickerPackMetadata stickerPackMetadata = message.A0w;
        if (stickerPackMetadata == null || (str = stickerPackMetadata.A04) == null || str.length() == 0) {
            return false;
        }
        C273418w.A0G(this.A02);
        ParticipantInfo participantInfo = message.A0L;
        return (participantInfo == null || participantInfo.A0G.f3830id == null) ? false : true;
    }
}
