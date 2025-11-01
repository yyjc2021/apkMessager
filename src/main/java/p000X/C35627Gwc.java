package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Gwc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35627Gwc implements InterfaceC76223ei {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C34053G2c A02;
    public final /* synthetic */ GKX A03;
    public final /* synthetic */ Runnable A04;
    public final /* synthetic */ String A05;

    public C35627Gwc(FbUserSession fbUserSession, C273418w c273418w, C34053G2c c34053G2c, GKX gkx, Runnable runnable, String str) {
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A03 = gkx;
        this.A04 = runnable;
        this.A02 = c34053G2c;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains("check_pending_tasks_status")) {
            FbUserSession fbUserSession = this.A00;
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 98472);
            String str = this.A05;
            C30259EFm c30259EFm = new C30259EFm(6, this.A02, fbUserSession, this.A01, this.A03, this.A04);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c30259EFm);
            if (interfaceExecutorC879147rARm.CtE(new C35640Gwp(mailboxFeature, mailboxFutureImplA06, str, 0))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
