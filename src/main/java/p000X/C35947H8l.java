package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.H8l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35947H8l implements C4LW {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ReadReplyReminderPushDataHandlerImpl A02;
    public final /* synthetic */ PushProperty A03;
    public final /* synthetic */ C5Y9 A04;
    public final /* synthetic */ Long A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ Executor A08;

    public C35947H8l(C273418w c273418w, ThreadKey threadKey, ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl, PushProperty pushProperty, C5Y9 c5y9, Long l, String str, List list, Executor executor) {
        this.A02 = readReplyReminderPushDataHandlerImpl;
        this.A01 = threadKey;
        this.A06 = str;
        this.A03 = pushProperty;
        this.A04 = c5y9;
        this.A08 = executor;
        this.A07 = list;
        this.A05 = l;
        this.A00 = c273418w;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        if (!AnonymousClass001.A1U(obj)) {
            ((C5JT) C273418w.A0D(this.A02.A03)).A06(this.A01, "not_ongoing_conversation", this.A06, "read", this.A03.A0C, null);
            return;
        }
        ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl = this.A02;
        C5Y9 c5y9 = this.A04;
        Executor executor = this.A08;
        List list = this.A07;
        long jLongValue = this.A05.longValue();
        ThreadKey threadKey = this.A01;
        long j = Long.parseLong(this.A06);
        PushProperty pushProperty = this.A03;
        Object objA0D = C273418w.A0D(this.A00);
        boolean zA05 = ((C78773lK) C272118f.A01(81983)).A05();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y9.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxT(mailboxFutureImplA04, c5y9, list, 1, jLongValue, j, zA05), false);
        mailboxFutureImplA04.addResultCallback(executor, new C30265EFs(7, pushProperty, readReplyReminderPushDataHandlerImpl, objA0D, threadKey));
    }
}
