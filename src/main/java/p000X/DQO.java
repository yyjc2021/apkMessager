package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;

/* loaded from: classes6.dex */
public final class DQO implements InterfaceC30124E9k {
    public final /* synthetic */ SharedLinksTabContentImplementation A00;

    public DQO(SharedLinksTabContentImplementation sharedLinksTabContentImplementation) {
        this.A00 = sharedLinksTabContentImplementation;
    }

    @Override // p000X.InterfaceC30124E9k
    public void Buh(C23948BRz c23948BRz) {
        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A00;
        FbUserSession fbUserSession = sharedLinksTabContentImplementation.A01;
        Context contextA00 = C41681s6.A00(sharedLinksTabContentImplementation.A06);
        Uri uri = (Uri) c23948BRz.A03;
        ThreadKey threadKey = sharedLinksTabContentImplementation.A09;
        c140926iVA0d.A0L(contextA00, uri, fbUserSession, threadKey.A15() ? EnumC93794aH.A0i : (threadKey.A1T() || threadKey.A17()) ? EnumC93794aH.A13 : EnumC93794aH.A1V);
        sharedLinksTabContentImplementation.A0B.A05(fbUserSession, SharedLinksTabContentImplementation.A0E);
    }

    @Override // p000X.InterfaceC30124E9k
    public void CQq() {
        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A00;
        ((C209259xE) C273418w.A0D(sharedLinksTabContentImplementation.A04)).A00(FOX.A0b, sharedLinksTabContentImplementation.A01, sharedLinksTabContentImplementation.A09, 6);
    }
}
