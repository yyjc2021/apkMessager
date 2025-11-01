package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Gwa */
/* loaded from: classes7.dex */
public final class C35625Gwa implements InterfaceC76223ei {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GQ8 A02;
    public final /* synthetic */ MailboxCallback A03;
    public final /* synthetic */ String A04;

    public C35625Gwa(FbUserSession fbUserSession, GQ8 gq8, MailboxCallback mailboxCallback, String str, long j) {
        this.A02 = gq8;
        this.A00 = j;
        this.A04 = str;
        this.A03 = mailboxCallback;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains("tam_query_report")) {
            GQ8 gq8 = this.A02;
            long j = this.A00;
            String str = this.A04;
            MailboxCallback mailboxCallback = this.A03;
            FbUserSession fbUserSession = this.A01;
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 100148);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35647Gww(mailboxFeature, mailboxFutureImplA04, str, 3, j), false);
            mailboxFutureImplA04.Cwv(C273418w.A0E(gq8.A01)).D4A(new EDN(19, mailboxCallback, fbUserSession, gq8));
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
