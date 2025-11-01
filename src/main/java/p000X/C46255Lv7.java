package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* renamed from: X.Lv7 */
/* loaded from: classes9.dex */
public final class C46255Lv7 extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f2769$t = 1;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46255Lv7(FbUserSession fbUserSession, C71L c71l, SettableFuture settableFuture, String str) {
        super("sticker_search_status_query");
        this.A00 = fbUserSession;
        this.A02 = c71l;
        this.A03 = str;
        this.A01 = settableFuture;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        if (this.f2769$t == 0) {
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
            C71Q c71q = (C71Q) this.A02;
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c71q.A04, anonymousClass473, 99765);
            String str = this.A03;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new L7O(mailboxFeature, mailboxFutureImplA04, str, 1), false);
            c71q.A02 = (C4AO) mailboxFutureImplA04.addResultCallback(new Ns8(anonymousClass473, c71q, this.A01, str, 5));
            return;
        }
        AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A00;
        C46258LvA c46258LvA = (C46258LvA) AbstractC29061Hl.A06(anonymousClass4732, 66926);
        C71L c71l = (C71L) this.A02;
        String str2 = this.A03;
        boolean z = c71l.A0H;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c46258LvA.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C58998TgV(mailboxFutureImplA042, c46258LvA, str2, z), false);
        c71l.A03 = (C4AO) mailboxFutureImplA042.addResultCallback(new Ns8(anonymousClass4732, c71l, this.A01, str2, 14));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46255Lv7(FbUserSession fbUserSession, C71Q c71q, SettableFuture settableFuture, String str) {
        super("gif_search_status_query");
        this.A00 = fbUserSession;
        this.A02 = c71q;
        this.A03 = str;
        this.A01 = settableFuture;
    }
}
