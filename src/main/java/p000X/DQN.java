package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;

/* loaded from: classes6.dex */
public final class DQN implements InterfaceC30124E9k {
    public final /* synthetic */ AdvancedCryptoSharedLinksTabContentImplementation A00;

    public DQN(AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation) {
        this.A00 = advancedCryptoSharedLinksTabContentImplementation;
    }

    @Override // p000X.InterfaceC30124E9k
    public void Buh(C23948BRz c23948BRz) {
        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A00;
        FbUserSession fbUserSession = advancedCryptoSharedLinksTabContentImplementation.A01;
        Context contextA00 = C41681s6.A00(advancedCryptoSharedLinksTabContentImplementation.A07);
        Uri uri = (Uri) c23948BRz.A03;
        ThreadKey threadKey = advancedCryptoSharedLinksTabContentImplementation.A0A;
        c140926iVA0d.A0L(contextA00, uri, fbUserSession, threadKey.A15() ? EnumC93794aH.A0i : (threadKey.A1T() || threadKey.A17()) ? EnumC93794aH.A13 : EnumC93794aH.A1V);
        advancedCryptoSharedLinksTabContentImplementation.A0C.A05(fbUserSession, AdvancedCryptoSharedLinksTabContentImplementation.A0L);
    }

    @Override // p000X.InterfaceC30124E9k
    public void CQq() {
        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A00;
        ((C209259xE) C273418w.A0D(advancedCryptoSharedLinksTabContentImplementation.A04)).A00(FOX.A0b, advancedCryptoSharedLinksTabContentImplementation.A01, advancedCryptoSharedLinksTabContentImplementation.A0A, 6);
    }
}
