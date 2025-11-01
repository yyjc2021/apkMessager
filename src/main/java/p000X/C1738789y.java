package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.89y */
/* loaded from: classes5.dex */
public final class C1738789y {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final SettableFuture A00(long j) {
        C5Q4 c5q4 = (C5Q4) C273418w.A0D(this.A01);
        SettableFuture settableFutureA0f = C18N.A0f();
        C37781kC c37781kCA01 = C5Q4.A01(c5q4);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kCA01.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751e, "loadTamClientMessageRangeGetLatestRange");
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59008Tgf(iA02, 5, j, c1070751e, c37781kCA01), false), iA02);
        c1070751e.addResultCallback(new C187358rd(settableFutureA0f, 9));
        return settableFutureA0f;
    }

    public final SettableFuture A01(ThreadKey threadKey, MailboxCallback mailboxCallback) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C2S9 c2s9 = (C2S9) C273418w.A0D(this.A03);
        long jA0x = threadKey.A0x();
        c2s9.A01(new C35643Gws(1, mailboxCallback, this, settableFutureA0f, threadKey), Integer.valueOf(ThreadKey.A00(threadKey.A06)), jA0x);
        return settableFutureA0f;
    }

    public final void A02(long j) {
        C37781kC c37781kCA01 = C5Q4.A01((C5Q4) C273418w.A0D(this.A01));
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kCA01.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751e, "runTamClientMessageRangeForAttachmentLoadMoreBefore");
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59008Tgf(iA02, 1, j, c1070751e, c37781kCA01), false), iA02);
    }
}
