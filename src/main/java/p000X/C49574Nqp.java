package p000X;

import com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation;
import com.facebook.user.model.User;

/* renamed from: X.Nqp */
/* loaded from: classes9.dex */
public final class C49574Nqp implements C4Bx {
    public final /* synthetic */ SecretConversationLegacyOpenThreadBannerImplementation A00;

    public C49574Nqp(SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation) {
        this.A00 = secretConversationLegacyOpenThreadBannerImplementation;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        C24750yX.A0G(user, 0);
        SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = this.A00;
        AbstractC27820D5w.A00(secretConversationLegacyOpenThreadBannerImplementation.A01, secretConversationLegacyOpenThreadBannerImplementation.A03, user);
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0E("SecretConversationLegacyOpenThreadBannerImplementation", AbstractC10760Rg.A1C(AbstractC165597oP.A00(534), th));
    }
}
