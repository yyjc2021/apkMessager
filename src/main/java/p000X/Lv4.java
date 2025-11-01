package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* loaded from: classes9.dex */
public final class Lv4 extends AbstractC63362tn {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C71L A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lv4(FbUserSession fbUserSession, C71L c71l, SettableFuture settableFuture, String str) {
        super("sticker_search_results_query");
        this.A01 = c71l;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A02 = settableFuture;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        C71L c71l = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        SettableFuture settableFuture = this.A02;
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 66926);
        long j = c71l.A07;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59010Tgh(mailboxFeature, mailboxFutureImplA04, str, 2, j), false);
        c71l.A02 = (C4AO) mailboxFutureImplA04.addResultCallback(new L7P(settableFuture, c71l, 22));
    }
}
