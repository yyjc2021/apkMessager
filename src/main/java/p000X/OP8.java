package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OP8 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $bypassCache;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C273418w $mailboxSticker$delegate;
    public final /* synthetic */ String $searchTerm;
    public final /* synthetic */ SettableFuture $settableFuture;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ String $threadViewSessionId;
    public final /* synthetic */ C71L this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP8(FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, C71L c71l, SettableFuture settableFuture, String str, String str2, boolean z) {
        super(1);
        this.this$0 = c71l;
        this.$searchTerm = str;
        this.$bypassCache = z;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$threadViewSessionId = str2;
        this.$mailboxSticker$delegate = c273418w;
        this.$settableFuture = settableFuture;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Number number = (Number) obj;
        C71L c71l = this.this$0;
        C46258LvA c46258LvA = (C46258LvA) C273418w.A0D(this.$mailboxSticker$delegate);
        String str = this.$searchTerm;
        double dA05 = this.this$0.A0J ? AbstractC36438HSt.A05(r1.A08) : 1.0d;
        int i = this.$searchTerm.length() == 0 ? 2 : this.this$0.A06;
        C71L c71l2 = this.this$0;
        String str2 = c71l2.A0E;
        String str3 = c71l2.A0D;
        boolean z = c71l2.A0I;
        boolean z2 = this.$bypassCache;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339988138102611L);
        if (!ThreadKey.A0r(this.$threadKey)) {
            number = null;
        }
        String strA0v = C18N.A0v(C1CO.A08(), 36882516262126974L);
        String str4 = this.this$0.A0F;
        String str5 = this.$threadViewSessionId;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46258LvA.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59100TiD(mailboxFutureImplA04, c46258LvA, number, str, str2, str3, strA0v, str4, str5, dA05, i, z, z2, zA1X), false);
        c71l.A01 = (C4AO) mailboxFutureImplA04.addResultCallback(new Ns8(this.$fbUserSession, this.this$0, this.$settableFuture, this.$searchTerm, 15));
        return C0Es.A00;
    }
}
