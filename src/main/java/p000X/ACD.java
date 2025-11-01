package p000X;

import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.messagectahandler.ShareContactMessageCtaHandler;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class ACD implements InterfaceC21952AdB {
    public final /* synthetic */ ShareContactMessageCtaHandler A00;

    public ACD(ShareContactMessageCtaHandler shareContactMessageCtaHandler) {
        this.A00 = shareContactMessageCtaHandler;
    }

    @Override // p000X.InterfaceC21952AdB
    public void Ccy(User user) {
        Uri uriA0A;
        ShareContactMessageCtaHandler shareContactMessageCtaHandler = this.A00;
        ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A02("user_type", user.A0X.toString());
        try {
            if (user.A0B()) {
                C273418w.A0G(shareContactMessageCtaHandler.A03);
                uriA0A = AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(343), user.A17));
                C24750yX.A0F(uriA0A);
            } else {
                uriA0A = ((C122035or) C273418w.A0D(shareContactMessageCtaHandler.A03)).A0A(user.A17);
                C24750yX.A0F(uriA0A);
            }
            ((C140926iV) C273418w.A0D(shareContactMessageCtaHandler.A02)).A0M(shareContactMessageCtaHandler.A00, uriA0A, shareContactMessageCtaHandler.A01, "ShareContactMessageCtaHandler.ShareContactCtaHelper.FetchUserCallback");
        } catch (Exception e) {
            ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A05("contact_share_message", e.getMessage());
            ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A03("contact_share_cta_message_failed", null);
        }
    }
}
