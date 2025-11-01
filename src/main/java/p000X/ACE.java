package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes5.dex */
public final class ACE implements InterfaceC21952AdB {
    public final /* synthetic */ ShareContactViewProfileCtaHandler A00;

    public ACE(ShareContactViewProfileCtaHandler shareContactViewProfileCtaHandler) {
        this.A00 = shareContactViewProfileCtaHandler;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009f: IGET (r0 I:com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler) = (r3 I:X.ACE) X.ACE.A00 com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler, block:B:35:0x009f */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.ACE] */
    @Override // p000X.InterfaceC21952AdB
    public void Ccy(User user) {
        ?? r3;
        try {
            ShareContactViewProfileCtaHandler shareContactViewProfileCtaHandler = this.A00;
            ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A02("user_type", user.A0X.toString());
            if (user.A0D()) {
                FbUserSession fbUserSession = shareContactViewProfileCtaHandler.A01;
                C8VC c8vc = (C8VC) C273418w.A0D(shareContactViewProfileCtaHandler.A05);
                String str = user.A17;
                C24750yX.A0C(str);
                C1E6.A0E(new C190848yh(1, fbUserSession, user, shareContactViewProfileCtaHandler), c8vc.A03(fbUserSession, str), (ExecutorService) C272118f.A01(16421));
                return;
            }
            C8VI c8vi = (C8VI) C273418w.A0D(shareContactViewProfileCtaHandler.A02);
            FbUserSession fbUserSession2 = shareContactViewProfileCtaHandler.A01;
            if (c8vi.A04(shareContactViewProfileCtaHandler.A00, fbUserSession2, null, user, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "share_contact_xma_view_profile", "button", true))) {
                return;
            }
            ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A02("can_view_profile", ((C208769vz) C272118f.A01(69125)).A00(shareContactViewProfileCtaHandler.A00, fbUserSession2, null, user) ? "True" : "False");
            ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A05("contact_share_view_profile", "Contextual Profile Launch Failed");
            ShareContactViewProfileCtaHandler.A00(fbUserSession2, shareContactViewProfileCtaHandler, user);
        } catch (Exception e) {
            ((C181108fd) C273418w.A0D(r3.A00.A04)).A05("contact_share_view_profile", e.getMessage());
        }
    }
}
