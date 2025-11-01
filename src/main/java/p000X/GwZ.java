package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GwZ implements InterfaceC76223ei {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32931FfM A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public GwZ(FbUserSession fbUserSession, C32931FfM c32931FfM, SettableFuture settableFuture, String str) {
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A01 = c32931FfM;
        this.A02 = settableFuture;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) throws NumberFormatException {
        if (set == null || !set.contains("rtc_contact_social_context")) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 65706);
        long j = Long.parseLong(this.A03);
        C32931FfM c32931FfM = this.A01;
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c32931FfM.A01).A00("3527223753976444");
        C30265EFs c30265EFs = new C30265EFs(8, this.A02, c32931FfM, fbUserSession, this);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c30265EFs);
        if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(27, j, privacyContextA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
